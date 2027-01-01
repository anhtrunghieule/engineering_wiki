def main():
    a, b, c, d = map(int, input().split())
    max = a
    if (b > max):
        max = b
    if (c > max):
        max = c
    if (d > max):
        max = d
    print(max)

if __name__ == "__main__":
    main()