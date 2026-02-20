package examen;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class testFecha {
	Fecha f1 = new Fecha();

	@Test
	void CP1() {
		boolean resultadoEsperado = false;
		boolean resultadoObtenido = f1.validarFecha(0, 0, 0);
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP2() {
		boolean resultadoEsperado = false;
		boolean resultadoObtenido = f1.validarFecha(1, 0, 0);
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP3() {
		boolean resultadoEsperado = false;
		boolean resultadoObtenido = f1.validarFecha(1, 1, 0);
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP4() {
		boolean resultadoEsperado = true;
		boolean resultadoObtenido = f1.validarFecha(1, 1, 1);
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP5() {
		boolean resultadoEsperado = false;
		boolean resultadoObtenido = f1.validarFecha(32, 1, 1);
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP6() {
		boolean resultadoEsperado = true;
		boolean resultadoObtenido = f1.validarFecha(1, 2, 1);
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP7() {
		boolean resultadoEsperado = true;
		boolean resultadoObtenido = f1.validarFecha(1, 4, 1);
		assertEquals(resultadoEsperado, resultadoObtenido);
	}
	
	@Test
	void CP8() {
		boolean resultadoEsperado = true;
		boolean resultadoObtenido = f1.validarFecha(1, 5, 1);
		assertEquals(resultadoEsperado, resultadoObtenido);
	}

}
