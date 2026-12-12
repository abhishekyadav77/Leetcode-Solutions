WITH latest AS (
    SELECT product_id,
           MAX(CASE WHEN change_date <= '2019-08-16'
                    THEN change_date END) AS last_change
    FROM Products
    GROUP BY product_id
)
SELECT l.product_id, COALESCE(p.new_price, 10) AS price
FROM latest AS l
LEFT JOIN Products AS p
  ON p.product_id = l.product_id
 AND p.change_date = l.last_change;