package crm.repository;


import crm.account.dto.AccountDto;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class AccountRepository {

	private final JdbcTemplate jdbcTemplate;
	private SimpleJdbcInsert simpleJdbcInsert;

	private final String GET_ROOT = "SELECT id FROM sys_account WHERE del = 0 AND permission_id = 4 AND username = ?";

	private final String GET_RETAIL_DIRECTOR = "SELECT id FROM sys_account WHERE del = 0 AND permission_id = 3 AND JSON_CONTAINS(direction_json, '2') AND username = ?";

	@PostConstruct
	void init() {
		simpleJdbcInsert = new SimpleJdbcInsert(jdbcTemplate)
				.withTableName("sys_account")
				.usingGeneratedKeyColumns("id");
	}

	public long insertAccount(AccountDto a) {
		Map<String, Object> p = new HashMap<>();
		p.put("username", a.username());
		p.put("name", a.name());
		p.put("fio", a.fio());
		p.put("password", a.password());
		p.put("birthday", a.birthday());
		p.put("email", a.email());
		p.put("telefon", a.telefon());
		p.put("comment", a.comment());
		p.put("permission_id", a.permissionId());
		p.put("object_json", a.objectJson());
		p.put("direction_json", a.directionJson());
		p.put("object_types", a.objectTypes());
		p.put("disabled", a.disabled());
		p.put("del", a.del());
		p.put("color", a.color());
		p.put("chief_id", a.chiefId());
		p.put("is_chief", a.isChief());
		p.put("chat_id", a.chatId());
		p.put("viewer_id", a.viewerId());
		p.put("bot_action", a.botAction());
		p.put("bot_action_step", a.botActionStep());
		p.put("bot_cancel", a.botCancel());
		p.put("landline_phone", a.landlinePhone());
		p.put("is_personal_vertical", a.isPersonalVertical());
		p.put("office_id", a.officeId());
		return simpleJdbcInsert.executeAndReturnKey(p).longValue();
	}

	public void insertTypes(long accountId, List<Integer> typeIds) {
		String sql = "INSERT INTO account_types (account_id, type_id) VALUES (?, ?)";
		List<Object[]> batch = new ArrayList<>();
		for (Integer typeId : typeIds) {
			batch.add(new Object[]{accountId, typeId});
		}
		jdbcTemplate.batchUpdate(sql, batch);
	}

	public void insertDirections(long accountId, List<Integer> dirIds) {
		String sql = "INSERT INTO account_directions (account_id, direction_id) VALUES (?, ?)";
		List<Object[]> batch = new ArrayList<>();
		for (Integer dirId : dirIds) {
			batch.add(new Object[]{accountId, dirId});
		}
		jdbcTemplate.batchUpdate(sql, batch);
	}

	private Long findIdByQuery(String sql, String userName){
		Long id = jdbcTemplate.query(sql, (rs, rowNum) -> rs.getObject("id", Long.class),
						userName
				)
				.stream()
				.findFirst()
				.orElse(null);

		return id;
	}

	public Long getRoot(String userName){

		Long id = findIdByQuery(GET_ROOT, userName);

		return id;
	}

	public Long getRetailDirector(String userName){

		Long id = findIdByQuery(GET_RETAIL_DIRECTOR, userName);

		return id;
	}
}