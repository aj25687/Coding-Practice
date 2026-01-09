# join class on cqa class
# not so self driving

# Recommended imports for all problems
# Some problems may require more
import sys
import math
import string
cases = int(sys.stdin.readline().rstrip())
for caseNum in range(cases):
    line = sys.stdin.readline().rstrip()
    num = line.split(':')
    speed = float(num[0])
    distance = float(num[1])
    if speed >= distance:
        print("SWERVE")
    elif speed*5 >= distance:
        print("BRAKE")
    else:
        print("SAFE")

    

