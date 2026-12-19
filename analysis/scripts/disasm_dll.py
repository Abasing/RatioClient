import sys
import pefile
from capstone import Cs, CS_ARCH_X86, CS_MODE_64

DLL = r"C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\natives-placeholder"
DLL = r"D:\Badlion\Launcher\Badlion Client\native-modules\badlion_js.dll"
if len(sys.argv) > 1 and sys.argv[1].endswith(".dll"):
    DLL = sys.argv.pop(1)

pe = pefile.PE(DLL)
base = pe.OPTIONAL_HEADER.ImageBase
md = Cs(CS_ARCH_X86, CS_MODE_64)
md.detail = False

for arg in sys.argv[1:]:
    addr = int(arg, 16)
    start = addr
    off = pe.get_offset_from_rva(addr - base)
    code = pe.__data__[off:off + 0x80]
    print(f"=== {addr:#x} offset {off:#x} ===")
    for insn in md.disasm(code, addr):
        print(f"{insn.address:08x}: {insn.mnemonic:8s} {insn.op_str}")
        if insn.mnemonic == "ret" and insn.address > start:
            break
