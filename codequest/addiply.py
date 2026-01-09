import sys
import math
import string
cases = int(sys.stdin.readline().rstrip())
for caseNum in range(cases):
    line = sys.stdin.readline().rstrip()
    nums = line.split(' ')
    add = int(nums[0])+int(nums[1])
    multiply = int(nums[0])*int(nums[1])
    print(add,multiply)