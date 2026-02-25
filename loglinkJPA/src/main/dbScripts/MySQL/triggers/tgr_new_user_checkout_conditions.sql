
DELIMITER $$

USE `gplog`$$

CREATE
    /*!50017 DEFINER = 'qbaray'@'%' */
    TRIGGER `tgr_new_user_checkout_conditions` AFTER INSERT ON `users` 
    FOR EACH ROW BEGIN
	INSERT INTO basic_check_out_conditions (id, checkout_condition, isdeleted, user_id, check_order)
	VALUES (CONCAT(NEW.id, '1'),'Development','N', NEW.id, 1);
	INSERT INTO basic_check_out_conditions (id, checkout_condition, isdeleted, user_id, check_order)
	VALUES (CONCAT(NEW.id, '2'),'Testing','N', NEW.id, 2);
	INSERT INTO basic_check_out_conditions (id, checkout_condition, isdeleted, user_id, check_order)
	VALUES (CONCAT(NEW.id, '3'),'Reviewed','N', NEW.id, 3);
	INSERT INTO basic_check_out_conditions (id, checkout_condition, isdeleted, user_id, check_order)
	VALUES (CONCAT(NEW.id, '4'),'Committed','N', NEW.id, 4);
    END;
$$

DELIMITER ;