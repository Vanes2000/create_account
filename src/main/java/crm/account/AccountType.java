package crm.account;

import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public enum AccountType {

	DBA(4,1,List.of(1,2,3,4,5,6,7),1),

	//Вертикаль аккаунтов на Рознице:
	DIRECTOR_RETAIL(3,1,List.of(2),1),
	CUP_RETAIL(3,1,List.of(2),1),
	MANAGER_RETAIL(1,0,List.of(2),1),

	//Вертикаль Логистики:
	DIRECTOR_LOGISTICS(3, 1, List.of(1,6), 1),
	RUK_FILL_LOGISTICS(15,1,List.of(1,6), 1),
	MANAGER_LOGISTICS(1,1,List.of(1,6), 1),
	FOREMAN_LOGISTICS(13,0,List.of(1,6), 1),

    //Вертикаль Стройки:
	DIRECTOR_CONSTRUCTION(3, 1, List.of(7), 1),
	RUK_FILL_CONSTRUCTION(15, 1, List.of(7), 1),
	MANAGER_CONSTRUCTION(1, 0, List.of(7), 1),
	MOSP_CONSTRUCTION(24, 1, List.of(7), 1),
	FOREMAN_CONSTRUCTION(25, 1, List.of(7), 1),
	SPECIALIST_CONSTRUCTION(29, 1, List.of(7), 1),

	//Аккаунты, которые не входят в вертикаль
	//Отдел контроля качества:
	ROKK(17, 1, List.of(1,2,6,7), 0),
	ОКК(8, 0, List.of(1,2,6,7), 0),

	//Оператор баз данных:
	OBD(7, 0, List.of(1,2,6,7), 0),

	//Бухгалтерия:
	HEAD_ACCOUNTANTS(22, 1, List.of(1,2,6,7), 0),
	ACCOUNTANT(12, 0, List.of(1,2,6,7), 0),

	//РМУ
	RMU(16, 1, List.of(1,2,6,7), 0),
	//СМУ
	SMU(19, 0, List.of(1,2,6,7), 0);

	private final int permission_id;
	private final int is_chief;
	private final List<Integer> direction_json;
	private final int is_personal_vertical;

	public int getPermissionId( ) {
		return permission_id;
	}

	public int getIsChief( ) {
		return is_chief;
	}

	public List<Integer> getDirection( ) {
		return direction_json;
	}

	public int getIsPersonalVertical( ) {
		return is_personal_vertical;
	}

}