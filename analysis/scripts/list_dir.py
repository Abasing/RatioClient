import os
import sys

for p in sys.argv[1:]:
    print('==', p)
    try:
        for e in sorted(os.listdir(p)):
            print('  ', e)
    except Exception as ex:
        print('  err', ex)


if __name__ == '__main__':
    main()
