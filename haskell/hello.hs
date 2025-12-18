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