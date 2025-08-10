bean.id.1=entier1
entier1.class=observer.Entier
entier1.property.1=valeur
entier1.property.1.param.1=9
entier1.property.2=observer
entier1.property.2.param.1=observateur1
entier1.property.3=observer
entier1.property.3.param.1=observateur2

bean.id.2=observateur1
observateur1.class=observer.EntierObserver
observateur1.property.1=nom
observateur1.property.1.param.1=obs_1

bean.id.3=observateur2
observateur2.class=observer.EntierObserver
observateur2.property.1=nom
observateur2.property.1.param.1=obs_2

bean.id.4=conditionPaire
conditionPaire.class=observer.ConditionPaire

bean.id.5=operationPlus1
operationPlus1.class=observer.OperationPlus
operationPlus1.property.1=operande
operationPlus1.property.1.param.1=1

bean.id.6=operationPlus2
operationPlus2.class=observer.OperationPlus
operationPlus2.property.1=operande
operationPlus2.property.1.param.1=2

bean.id.7=CommandePlus1Paire
CommandePlus1Paire.class=observer.CommandeEntier
CommandePlus1Paire.property.1=operation
CommandePlus1Paire.property.1.param.1=operationPlus1
CommandePlus1Paire.property.2=condition
CommandePlus1Paire.property.2.param.1=conditionPaire

bean.id.8=CommandePlus1
CommandePlus1.class=observer.CommandeEntier
CommandePlus1.property.1=operation
CommandePlus1.property.1.param.1=operationPlus1
CommandePlus1.property.2=condition
CommandePlus1.property.2.param.1=toujoursVrai

bean.id.9=CommandePlus2
CommandePlus2.class=observer.CommandeEntier
CommandePlus2.property.1=operation
CommandePlus2.property.1.param.1=operationPlus2
CommandePlus2.property.2=condition
CommandePlus2.property.2.param.1=conditionPaire

bean.id.10=toujoursVrai
toujoursVrai.class=observer.Vrai










