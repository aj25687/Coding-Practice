x :: Integer
x = 8
y :: Int
y = 10
-- int can go up to 32, integer is unbound
-- these variables are constant, unchanging
z :: Bool
z = False
m :: String
m = "hi"
c :: Char
c = 'h'
j :: [Integer]
j = [1,2,3,4]
k :: (Int, String)
k = (5, "hi")
f :: Num a => a->a
f x = 2*x

n = f 5

g :: Integer -> Integer -> Integer
g x y = x*y

meow :: (Ord a, Num a) => a -> a
meow x = if x>10 then x + 5 else x

guard :: (Ord a, Num a) => a -> String
guard p
  |p>20 = "weee"
  |p>15 = "popppp"
  |p>10 = "cornnnn"
  |p>5 = "disnwyy"
  |otherwise = "brainwash"

o :: (Eq a, Num a) => a -> String
o test = case test of
  1 -> "abc"
  2 -> "def"
  3 -> "ghi"
  _ -> "sob"

main :: IO()
main = do
  putStrLn m --for string
  print j --for other things
  print (g 5 10)

--[4,3,2] ++ [4,2,1] = concatinates lists
-- 4:[3,2,1] --> adds 4 to the list  
-- maximum [list]
-- length [list]
-- filter filter (\x -> x>1) [4,3,2,9,1,4]. Responces :[4,3,2,9,4]
--  map (g 5) [3,4,5,6] -> gives [15,20,25,30]
-- l2 = [9..16]
-- [x+y | x<-l, y<-l2] -> [10,11,12,13,14,15,16,17,11,12,13,14,15,16,17,18,12,13,14,15,16,17,18,19,13,14,15,16,17,18,19,20,14,15,16,17,18,19,20,21,15,16,17,18,19,20,21,22,16,17,18,19,20,21,22,23,17,18,19,20,21,22,23,24]