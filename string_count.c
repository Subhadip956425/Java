#include <stdio.h>

int main() {
  char str[100];
  int count = 0;

  printf("Enter a string: ");
  fgets(str, 100, stdin);

  for (int i = 0; str[i] != '\0'; i++) {
    count++;
  }

  printf("The string has %d characters.\n", count);

  return 0;
}

