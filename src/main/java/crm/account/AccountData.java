package crm.account;


import java.util.List;

public class AccountData {

	//Направления
	public static final List<Integer> RETAIL_OBJECT_DIRECTIONS = List.of(2);
	public static final List<Integer> LOGISTICS_OBJECT_DIRECTIONS = List.of(1,6);
	public static final List<Integer> CONSTRUCTION_OBJECT_DIRECTIONS = List.of(7);
	public static final List<Integer> ALL_OBJECT_DIRECTIONS = List.of(1,2,3,4,5,6,7);

	//Типы
	public static final List<Integer> RETAIL_OBJECT_TYPES = List.of(8,9,10,11,12);
	public static final List<Integer> LOGISTICS_OBJECT_TYPES = List.of(1,2,3,4,5,6,7,8);
	public static final List<Integer> CONSTRUCTION_OBJECT_TYPES = List.of(13);
	public static final List<Integer> ALL_OBJECT_TYPES = List.of(1,2,3,4,5,6,7,8,9,10,11,12,13);




	//userName
	public static final String ROOT_USERNAME = "root";

	public static final String RETAIL_DIRECTOR = "Retail_Dir_12";


}
