package crm.account;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

@Getter
@RequiredArgsConstructor
public enum ObjectTypes {

	PYATEROCHKA(1),
	MAGNIT(2),
	SLATA(3),
	SMART(4),
	POKUPOCHKA(5),
	VICTORIA_BALTIA(6),
	VERNY(7),
	OZON(8),
	FIX_PRICE(9),
	SLK(10),
	X5(11),
	CHIZHIK(12),
	CONSTRUCTION(13);

	private final int id;

	public static final Set<ObjectTypes> RETAIL = Collections.unmodifiableSet(
			EnumSet.of(PYATEROCHKA, MAGNIT, SLATA, SMART, POKUPOCHKA, VICTORIA_BALTIA, VERNY)
	);

	public static final Set<ObjectTypes> ALL = EnumSet.allOf(ObjectTypes.class);
}
