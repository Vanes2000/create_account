package crm.account;

import lombok.RequiredArgsConstructor;

import java.util.List;


@RequiredArgsConstructor
public enum AccountRole {

	DBA(4,1,AccountData.ALL_OBJECT_DIRECTIONS,1),

	//Вертикаль аккаунтов на Рознице:
	DIRECTOR_RETAIL(3,1, AccountData.RETAIL_OBJECT_DIRECTIONS,1),
	CUP_RETAIL(2,1,AccountData.RETAIL_OBJECT_DIRECTIONS,1),
	MANAGER_RETAIL(1,0,AccountData.RETAIL_OBJECT_DIRECTIONS,1),

	//Вертикаль Логистики:
	DIRECTOR_LOGISTICS(3, 1, AccountData.LOGISTICS_OBJECT_DIRECTIONS, 1),
	RUK_FILL_LOGISTICS(15,1,AccountData.LOGISTICS_OBJECT_DIRECTIONS, 1),
	MANAGER_LOGISTICS(1,1,AccountData.LOGISTICS_OBJECT_DIRECTIONS, 1),
	FOREMAN_LOGISTICS(13,0,AccountData.LOGISTICS_OBJECT_DIRECTIONS, 1),

    //Вертикаль Стройки:
	DIRECTOR_CONSTRUCTION(3, 1, AccountData.CONSTRUCTION_OBJECT_DIRECTIONS, 1),
	RUK_FILL_CONSTRUCTION(15, 1, AccountData.CONSTRUCTION_OBJECT_DIRECTIONS, 1),
	MANAGER_CONSTRUCTION(1, 0, AccountData.CONSTRUCTION_OBJECT_DIRECTIONS, 1),
	MOSP_CONSTRUCTION(24, 1, AccountData.CONSTRUCTION_OBJECT_DIRECTIONS, 1),
	FOREMAN_CONSTRUCTION(25, 1, AccountData.CONSTRUCTION_OBJECT_DIRECTIONS, 1),
	SPECIALIST_CONSTRUCTION(29, 1, AccountData.CONSTRUCTION_OBJECT_DIRECTIONS, 1),

	//Аккаунты, которые не входят в вертикаль
	//Отдел контроля качества:
	ROKK(17, 1, AccountData.ALL_OBJECT_DIRECTIONS, 0),
	OKK(8, 0, AccountData.ALL_OBJECT_DIRECTIONS, 0),

	//Оператор баз данных:
	OBD(7, 0, AccountData.ALL_OBJECT_DIRECTIONS, 0),

	//Бухгалтерия:
	HEAD_ACCOUNTANTS(22, 1, AccountData.ALL_OBJECT_DIRECTIONS, 0),
	ACCOUNTANT(12, 0, AccountData.ALL_OBJECT_DIRECTIONS, 0),

	//РМУ
	RMU(16, 1, AccountData.ALL_OBJECT_DIRECTIONS, 0),

	//СМУ
	SMU(19, 0, AccountData.ALL_OBJECT_DIRECTIONS, 0),

	//Снабженец
	SNABZHENETS(10, 0, List.of(1,2,3,4,5,6,7), 0),

	//Специалист ВР
	SPESIALIST_VR(5, 0, AccountData.RETAIL_OBJECT_DIRECTIONS, 0),

	//Аналитик данных
	DATA_ANALYST(35, 0, List.of(1,2), 0),

	//ДМ
	DM(26, 0, AccountData.RETAIL_OBJECT_DIRECTIONS, 0);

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