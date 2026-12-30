import sys
sys.setrecursionlimit(20000)

def sum_even(a, n):
    if (n == 0):
        if (a[n] % 2 == 0):
            return a[n]
        else:
            return 0

    if (a[n] % 2 == 0):
        return a[n] + sum_even(a, n - 1)
    else:
        return sum_even(a, n - 1)

def main():
    n = int(input())
    a = list(map(int, input().split()))
    print(sum_even(a, n - 1))

if __name__ == "__main__":
    main()