# 📱 Guía de Actualización de Activities

Este documento describe cómo actualizar los Activities existentes para mostrar y trabajar con los nuevos campos.

---

## 1. TeacherDetailsActivity - Mostrar Saldos

### Agregar en el layout (activity_teacher_details.xml):

```xml
<!-- Sección de Saldos Anteriores -->
<TextView
    android:id="@+id/tv_saldo_section"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Saldos Anteriores"
    android:textSize="16sp"
    android:textStyle="bold"
    android:layout_marginTop="16dp" />

<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="horizontal"
    android:layout_marginTop="8dp">

    <EditText
        android:id="@+id/et_saldo_valija"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:hint="@string/saldo_valija_anterior"
        android:inputType="numberDecimal"
        android:layout_marginEnd="8dp" />

    <EditText
        android:id="@+id/et_saldo_gratuidad"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:hint="@string/saldo_gratuidad_anterior"
        android:inputType="number"
        android:layout_marginEnd="8dp" />

    <EditText
        android:id="@+id/et_saldo_utiles"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:hint="@string/saldo_utiles_restante"
        android:inputType="numberDecimal" />
</LinearLayout>

<!-- Mostrar Totales -->
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="horizontal"
    android:layout_marginTop="16dp">

    <TextView
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:text="Total Valija (Q):"
        android:textSize="14sp" />

    <TextView
        android:id="@+id/tv_total_valija"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:textSize="14sp"
        android:textStyle="bold" />
</LinearLayout>

<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="horizontal"
    android:layout_marginTop="8dp">

    <TextView
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:text="Total Gratuidad:"
        android:textSize="14sp" />

    <TextView
        android:id="@+id/tv_total_gratuidad"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:textSize="14sp"
        android:textStyle="bold" />
</LinearLayout>
```

### Código en TeacherDetailsActivity:

```java
// En onCreate(), después de obtener el maestro:
teacher = teacherDAO.getTeacherById(teacherId);

// Mostrar saldos anteriores
etSaldoValija.setText(String.valueOf(teacher.getSaldoValijaAnterior()));
etSaldoGratuidad.setText(String.valueOf(teacher.getSaldoGratuidadAnterior()));
etSaldoUtiles.setText(String.valueOf(teacher.getSaldoUtilesRestante()));

// Calcular y mostrar totales
updateTotals();

// En saveTeacher():
teacher.setSaldoValijaAnterior(Double.parseDouble(etSaldoValija.getText().toString()));
teacher.setSaldoGratuidadAnterior(Integer.parseInt(etSaldoGratuidad.getText().toString()));
teacher.setSaldoUtilesRestante(Double.parseDouble(etSaldoUtiles.getText().toString()));
```

---

## 2. AddSchoolActivity - Agregar Donación

### Agregar en el layout (activity_add_school.xml):

```xml
<EditText
    android:id="@+id/et_donacion_actual"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="@string/donacion_actual"
    android:inputType="numberDecimal"
    android:layout_marginBottom="8dp" />

<EditText
    android:id="@+id/et_saldo_donacion_anterior"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="@string/saldo_donacion_anterior"
    android:inputType="numberDecimal"
    android:layout_marginBottom="8dp" />
```

### Código:

```java
// En saveSchool():
school.setDonacionActual(Double.parseDouble(etDonacionActual.getText().toString().isEmpty() ? "0" : etDonacionActual.getText().toString()));
school.setSaldoDonacionAnterior(Double.parseDouble(etSaldoDonacionAnterior.getText().toString().isEmpty() ? "0" : etSaldoDonacionAnterior.getText().toString()));
```

---

## 3. AddMovementActivity - Agregar Persona que Retira

### Agregar en el layout (activity_add_movement.xml):

```xml
<EditText
    android:id="@+id/et_persona_retira"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="@string/persona_retira"
    android:inputType="text"
    android:layout_marginBottom="8dp" />
```

### Código:

```java
// En saveMovement():
movement.setPersonaQueRetira(etPersonaRetira.getText().toString());

// Validar que no esté vacío:
if (etPersonaRetira.getText().toString().trim().isEmpty()) {
    Toast.makeText(this, "Por favor ingrese quién retira el recurso", Toast.LENGTH_SHORT).show();
    return;
}
```

---

## 4. MovementsHistoryActivity - Mostrar Persona que Retira

### Actualizar el layout del item (item_movement.xml):

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="horizontal"
    android:layout_marginTop="8dp">

    <TextView
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:text="Retira:"
        android:textSize="12sp" />

    <TextView
        android:id="@+id/tv_persona_retira"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:textSize="12sp"
        android:textStyle="italic" />
</LinearLayout>
```

### Código en Adapter:

```java
// En onBindViewHolder():
tvPersonaRetira.setText(movement.getPersonaQueRetira());
```

---

## 5. Nueva Activity: ComplementoActivity (Opcional)

Para gestionar complemento por escuela:

```java
public class ComplementoActivity extends AppCompatActivity {
    
    private EditText etCantidadNinos;
    private EditText etMontoPorNino;
    private TextView tvTotal;
    private ComplementoDAO complementoDAO;
    private int escuelaId;
    private Complemento complemento;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complemento);
        
        // Obtener ID de escuela desde intent
        escuelaId = getIntent().getIntExtra("escuela_id", -1);
        
        initializeViews();
        complementoDAO = new ComplementoDAO(new DatabaseHelper(this));
        loadComplemento();
    }

    private void loadComplemento() {
        complemento = complementoDAO.getComplementoByEscuela(escuelaId);
        
        if (complemento != null) {
            etCantidadNinos.setText(String.valueOf(complemento.getCantidadNiños()));
            etMontoPorNino.setText(String.valueOf(complemento.getMontoPorNiño()));
        }
    }

    private void saveComplemento() {
        int cantidad = Integer.parseInt(etCantidadNinos.getText().toString().isEmpty() ? "0" : etCantidadNinos.getText().toString());
        double monto = Double.parseDouble(etMontoPorNino.getText().toString().isEmpty() ? "0" : etMontoPorNino.getText().toString());
        
        if (complemento == null) {
            complemento = new Complemento(escuelaId, cantidad, monto);
            complementoDAO.insertComplemento(complemento);
        } else {
            complemento.setCantidadNiños(cantidad);
            complemento.setMontoPorNiño(monto);
            complementoDAO.updateComplemento(complemento);
        }
        
        updateTotal();
    }

    private void updateTotal() {
        tvTotal.setText(String.format("Q %.2f", complemento.getTotal()));
    }
}
```

---

## 6. Actualizar AddTeacherActivity - Campo Valija en Quetzales

### Agregar en el layout (activity_add_teacher.xml):

```xml
<EditText
    android:id="@+id/et_valija_quetzales"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="@string/valija_quetzales"
    android:inputType="numberDecimal"
    android:layout_marginBottom="8dp" />
```

### Código en ResourceDAO o AddTeacherActivity:

```java
// Cuando se crea recurso de valija:
Resource valijaResource = new Resource(teacherId, Resource.TYPE_VALIJA, 0, valijaQuetzales);
resourceDAO.insertResource(valijaResource);
```

---

## 7. Validaciones Recomendadas

Agregar en validaciones generales:

```java
// Validar Persona que Retira no esté vacía
if (movement.getPersonaQueRetira().trim().isEmpty()) {
    errors.add("Debe indicar quién retira el recurso");
}

// Validar Valija en Quetzales sea positivo
if (resource.getValijaQuetzales() < 0) {
    errors.add("La valija en quetzales debe ser un número positivo");
}

// Validar cantidad de niños sea positivo
if (complemento.getCantidadNiños() < 0) {
    errors.add("La cantidad de niños debe ser positiva");
}
```

---

## ✅ Checklist de Implementación

- [ ] Actualizar TeacherDetailsActivity
- [ ] Actualizar AddSchoolActivity
- [ ] Actualizar AddMovementActivity
- [ ] Actualizar MovementsHistoryActivity
- [ ] Agregar validaciones
- [ ] Crear ComplementoActivity (opcional)
- [ ] Actualizar layouts XML
- [ ] Probar funcionalidad
- [ ] Compilar sin errores

---

**Nota**: Estos son ejemplos guía. Adapta según tu código existente.

