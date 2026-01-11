import sys
import math
import string
cases = int(sys.stdin.readline().rstrip())
for caseNum in range(cases):
    userwords = sys.stdin.readline().rstrip()
    words = userwords.split("\\|")
    word1 = []
    word2 = []
    for x in range(len(words[0])):
      word1.append(x)
    for y in range(len(words[1])):
      word2.append(y)
    word1.sort()
    word2.sort()
    for cases in range(len(words[0]):
      counter = 0
      if(word1[cases] == word2[cases]):
        counter = counter+1
    if(counter == len(words[0]) and words[0] != words[1]):
      print(words[0]+"|"+words[1],"= ANAGRAM")
    else:
      print(words[0]+"|"+words[1],"= NOT AN ANAGRAM")
