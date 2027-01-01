def main():
    a, b = map(float, input().split())
    if (a * b > 0):
        print("YES")
    else:
        print("NO")

if __name__ == "__main__":
    main()