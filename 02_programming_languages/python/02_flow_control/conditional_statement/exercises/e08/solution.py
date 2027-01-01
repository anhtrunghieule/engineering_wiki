def main():
    a, b = map(int, input().split())
    c = b - a
    if (c <= 50):
        result = 1484 * c
    elif (c <= 100):
        result = 1484 * 50 + 1533 * (c - 50)
    elif (c <= 200):
        result = 1484 * 50 + 1533 * 50 + 1786 * (c - 100)
    elif (c <= 300):
        result = 1484 * 50 + 1533 * 50 + 1786 * 100 + 2242 * (c - 200)
    elif (c <= 400):
        result = 1484 * 50 + 1533 * 50 + 1786 * 100 + 2242 * 100 + 2503 * (c - 300)
    else:
        result = 1484 * 50 + 1533 * 50 + 1786 * 100 + 2242 * 100 + 2503 * 100 + 2587 * (c - 400)
    result *= 1.1
    print(int(result))

if __name__ == "__main__":
    main()