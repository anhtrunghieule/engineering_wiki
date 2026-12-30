import math

def main():
    a, b, c = map(float, input().split())
    d = a + b + c
    p = d / 2
    s = math.sqrt(p * (p - a) * (p - b) * (p - c))
    print(f"{d:.2f} {s:.2f}")

if __name__ == "__main__":
    main()