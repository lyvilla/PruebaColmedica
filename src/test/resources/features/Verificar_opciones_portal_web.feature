#language: es
#Author: lisney villa
# encoding: utf-8


Característica: verificar las opciones del portal web
  Yo como usuario de del portal web
  Necesito verificar las opciones del portal
  Para verificar el comortamiento

  Escenario: Verificar opción Telemedicina
    Dado que el 'usuario' se encuentra en la pagina principal del portal web
    Cuando el usuario ingrese a la opcion Telemedicina
    Entonces debera ver el titulo 'Solicita y recibe tu cita'

  Escenario: Verificar opción Centros odontologicos
    Dado que el 'usuario' se encuentra en la pagina principal del portal web
    Cuando el usuario ingrese a la opcion Centros medicos
    Y de clic en la opcion Centros Odontologicos Colmedica
    Entonces debera ver el titulo en el mapa 'Escribe o selecciona tu ciudad:'
