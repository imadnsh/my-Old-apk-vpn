.class public abstract Ll11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf11;


# static fields
.field public static final $stable:I


# instance fields
.field private _inspectorValues:Lcx0;


# virtual methods
.method public final c()Lcx0;
    .locals 3

    iget-object v0, p0, Ll11;->_inspectorValues:Lcx0;

    if-nez v0, :cond_0

    new-instance v0, Lcx0;

    invoke-direct {v0}, Lcx0;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-interface {v1}, LXD0;->i()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lcx0;->a:Ljava/lang/String;

    invoke-virtual {p0, v0}, Ll11;->inspectableProperties(Lcx0;)V

    iput-object v0, p0, Ll11;->_inspectorValues:Lcx0;

    :cond_0
    return-object v0
.end method

.method public abstract create()Lg11;
.end method

.method public final getInspectableElements()LpQ1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LpQ1;"
        }
    .end annotation

    invoke-virtual {p0}, Ll11;->c()Lcx0;

    move-result-object v0

    iget-object v0, v0, Lcx0;->c:Loi;

    return-object v0
.end method

.method public final getNameFallback()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Ll11;->c()Lcx0;

    move-result-object v0

    iget-object v0, v0, Lcx0;->a:Ljava/lang/String;

    return-object v0
.end method

.method public final getValueOverride()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Ll11;->c()Lcx0;

    move-result-object v0

    iget-object v0, v0, Lcx0;->b:Ljava/lang/Object;

    return-object v0
.end method

.method public inspectableProperties(Lcx0;)V
    .locals 6

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v0

    new-instance v1, Lmb0;

    const/4 v2, 0x6

    invoke-direct {v1, v2}, Lmb0;-><init>(I)V

    invoke-static {v0, v1}, Lli;->M0([Ljava/lang/Object;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/reflect/Field;

    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v4

    const-class v5, Ll11;

    invoke-virtual {v4, v5}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v4

    if-nez v4, :cond_0

    const/4 v4, 0x1

    :try_start_0
    invoke-virtual {v3, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    iget-object v4, p1, Lcx0;->c:Loi;

    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v4, v3, v5}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public abstract update(Lg11;)V
.end method
