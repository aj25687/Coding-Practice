import sys
import math
import string
casesUser = int(sys.stdin.readline().rstrip())
for caseNum in range(casesUser):
    userwords = sys.stdin.readline().rstrip()
    words = userwords.split("|")
    list1 = sorted(words[0])
    list2 = sorted(words[1])
    if list1 == list2 and words[0] != words[1]:
        print(words[0]+"|"+words[1],"= ANAGRAM")
    else:
        print(words[0]+"|"+words[1],"= NOT AN ANAGRAM")
