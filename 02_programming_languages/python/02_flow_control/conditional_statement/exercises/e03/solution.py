def main():
    a, b = map(int, input().split())
    max = a
    if (b > max):
        max = b
    print(max)

if __name__ == "__main__":
    main()