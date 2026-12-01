INSERT INTO orderdetails
(burgername, quantity, totalcost, deliveryaddress, orderstatus, ordertime)
VALUES
  ('Veg-Burger', 2, 200.00, 'Fifth Avenue, New York, USA', 'PLACED', CURRENT_TIMESTAMP),
  ('Chicken-Burger', 4, 800.00, 'Baker Street, London, United Kingdom', 'PLACED', CURRENT_TIMESTAMP),
  ('Veg-Burger', 5, 500.00, 'Queen Street, Toronto, Canada', 'PLACED', DATEADD('MINUTE', -30, CURRENT_TIMESTAMP)),
  ('Veg-CrunchBurger', 3, 450.00, 'Martin Place, Sydney, Australia', 'CANCELLED', DATEADD('MINUTE', -10, CURRENT_TIMESTAMP)),
  ('Chicken-CrunchBurger', 2, 500.00, 'Bayfront Avenue, Singapore', 'DELIVERED', DATEADD('HOUR', -2, CURRENT_TIMESTAMP)),
  ('Chicken-Burger', 4, 800.00, 'Potsdamer Platz, Berlin, Germany', 'PLACED', CURRENT_TIMESTAMP);
COMMIT;
