"""Token-aware renaming of illegal Java identifiers in decompiled client sources.

Only three class names and 14 member names are Java keywords (do/if). All methods/fields named
do/if are renamed consistently to do_/if_ so override relationships are preserved; the three
classes become do_/if_. The compiled classes are remapped back to the original names later.
"""
import re

WS = re.compile(r'\s+')
ID = re.compile(r'[A-Za-z_$][A-Za-z0-9_$]*')
NUM = re.compile(r'0[xX][0-9a-fA-F_]+[lL]?|\d[\d_]*\.?[\d_]*([eE][+-]?\d+)?[fFdDlL]?')

KEYWORDS = set('''abstract assert boolean break byte case catch char class const continue default do double else enum
extends final finally float for goto if implements import instanceof int interface long native new package private
protected public return short static strictfp super switch synchronized this throw throws transient try void
volatile while true false null'''.split())


def tokenize(src):
    toks = []
    i = 0
    n = len(src)
    while i < n:
        c = src[i]
        if c in ' \t\r\n\f':
            m = WS.match(src, i)
            toks.append(('ws', m.group(0)))
            i = m.end()
        elif src.startswith('//', i):
            j = src.find('\n', i)
            j = n if j < 0 else j
            toks.append(('comment', src[i:j]))
            i = j
        elif src.startswith('/*', i):
            j = src.find('*/', i + 2)
            j = n if j < 0 else j + 2
            toks.append(('comment', src[i:j]))
            i = j
        elif c == '"':
            j = i + 1
            while j < n:
                if src[j] == '\\':
                    j += 2
                elif src[j] == '"':
                    j += 1
                    break
                else:
                    j += 1
            toks.append(('str', src[i:j]))
            i = j
        elif c == "'":
            j = i + 1
            while j < n:
                if src[j] == '\\':
                    j += 2
                elif src[j] == "'":
                    j += 1
                    break
                else:
                    j += 1
            toks.append(('char', src[i:j]))
            i = j
        elif c.isalpha() or c in '_$':
            m = ID.match(src, i)
            toks.append(('id', m.group(0)))
            i = m.end()
        elif c.isdigit():
            m = NUM.match(src, i)
            if m and m.end() > i:
                toks.append(('num', m.group(0)))
                i = m.end()
            else:
                toks.append(('punct', c))
                i += 1
        else:
            toks.append(('punct', c))
            i += 1
    return toks


PREFER_RENAME_PREV = {'.', 'new', 'class', 'extends', 'implements', 'instanceof',
                      '=', ',', '(', 'return', '?', '&', '|', '!', '+', '-', '*', '/', '%'}
KEEP_PREV_IF = {'{', '}', ';', ')', ':', 'else', None}


def rename_source(src):
    toks = tokenize(src)
    sig = [k for k, (kind, text) in enumerate(toks) if kind not in ('ws', 'comment')]
    index = {k: i for i, k in enumerate(sig)}

    def at(i):
        if i < 0 or i >= len(sig):
            return None, None
        return toks[sig[i]]

    changes = 0
    for k in sig:
        kind, text = toks[k]
        if kind != 'id' or text not in ('do', 'if'):
            continue
        i = index[k]
        pk, pt = at(i - 1)
        nk, nt = at(i + 1)
        if text == 'do':
            if nt == '{' and (pt in (';', '{', '}', ')', ':', 'else') or i == 0):
                new = 'do'
            else:
                new = 'do_'
        else:
            if nt != '(':
                new = 'if_'
            elif pt in PREFER_RENAME_PREV:
                new = 'if_'
            elif pt in ('>', ']'):
                new = 'if_'
            elif pk == 'id' and pt not in ('else', 'do', 'return', 'throw', 'new', 'case', 'assert'):
                new = 'if_'
            elif pt in KEEP_PREV_IF:
                # distinguish constructor `if(...)` from keyword `if (...)`
                k2, t2 = at(i + 2)
                k3, t3 = at(i + 3)
                is_ctor = (k2 == 'punct' and t2 == ')') or (
                    k2 == 'id' and t2 not in KEYWORDS and k3 == 'id' and t3 not in KEYWORDS)
                new = 'if_' if is_ctor else 'if'
            else:
                new = 'if_'
        if new != text:
            toks[k] = ('id', new)
            changes += 1
    return ''.join(t for _, t in toks), changes
