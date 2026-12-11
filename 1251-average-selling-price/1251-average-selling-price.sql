# Write your MySQL query statement below
SELECT
    p.product_id,
    IFNULL(ROUND(sum(p.price*u.units)/sum(u.units), 2),0) AS 'average_price'
FROM Prices p Left Join UnitsSold u
On p.product_id = u.product_id AND (u.purchase_date Between p.start_date AND p.end_date)
GROUP By product_id;
