def solve(text: str) -> None:
    """Counts and prints frequencies of English letters in a string.

    Pattern: Frequency array / Iteration
    Time Complexity: O(n)
    Space Complexity: O(1)

    Args:
        text: The input string whose alphabetic characters will be counted.
    """
    size = 26

    lower_frequency = [0] * size
    upper_frequency = [0] * size

    for letter in text:
        if "a" <= letter <= "z":
            lower_frequency[ord(letter) - ord("a")] += 1
        elif "A" <= letter <= "Z":
            upper_frequency[ord(letter) - ord("A")] += 1

    for i in range(size):
        if lower_frequency[i] > 0:
            lower_letter = chr(ord("a") + i)
            print(f"{lower_letter}: {lower_frequency[i]}")
        if upper_frequency[i] > 0:
            upper_letter = chr(ord("A") + i)
            print(f"{upper_letter}: {upper_frequency[i]}")
