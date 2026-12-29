.class public abstract Lgw2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lza;

.field public static final b:[LyF0;

.field public static final c:[Ljava/lang/StackTraceElement;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, Lza;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Lza;-><init>(I)V

    sput-object v0, Lgw2;->a:Lza;

    const/4 v0, 0x0

    new-array v0, v0, [LyF0;

    sput-object v0, Lgw2;->b:[LyF0;

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/StackTraceElement;

    sput-object v0, Lgw2;->c:[Ljava/lang/StackTraceElement;

    return-void
.end method

.method public static B(Landroidx/appcompat/app/AppCompatActivity;)Landroid/content/Intent;
    .locals 3

    invoke-virtual {p0}, Landroid/app/Activity;->getParentActivityIntent()Landroid/content/Intent;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getComponentName()Landroid/content/ComponentName;

    move-result-object v0

    invoke-static {p0, v0}, Lgw2;->D(Landroid/content/Context;Landroid/content/ComponentName;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_1

    const/4 v1, 0x0

    if-nez v0, :cond_1

    return-object v1

    :cond_1
    new-instance v2, Landroid/content/ComponentName;

    invoke-direct {v2, p0, v0}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    :try_start_1
    invoke-static {p0, v2}, Lgw2;->D(Landroid/content/Context;Landroid/content/ComponentName;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_2

    invoke-static {v2}, Landroid/content/Intent;->makeMainActivity(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object p0

    return-object p0

    :cond_2
    new-instance p0, Landroid/content/Intent;

    invoke-direct {p0}, Landroid/content/Intent;-><init>()V

    invoke-virtual {p0, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object p0
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    return-object p0

    :catch_0
    new-instance p0, Ljava/lang/StringBuilder;

    const-string v2, "getParentActivityIntent: bad parentActivityName \'"

    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\' in manifest"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "NavUtils"

    invoke-static {v0, p0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-object v1

    :catch_1
    move-exception p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static C(Landroidx/appcompat/app/AppCompatActivity;Landroid/content/ComponentName;)Landroid/content/Intent;
    .locals 2

    invoke-static {p0, p1}, Lgw2;->D(Landroid/content/Context;Landroid/content/ComponentName;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance v1, Landroid/content/ComponentName;

    invoke-virtual {p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1, v0}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {p0, v1}, Lgw2;->D(Landroid/content/Context;Landroid/content/ComponentName;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_1

    invoke-static {v1}, Landroid/content/Intent;->makeMainActivity(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Landroid/content/Intent;

    invoke-direct {p0}, Landroid/content/Intent;-><init>()V

    invoke-virtual {p0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object p0

    return-object p0
.end method

.method public static D(Landroid/content/Context;Landroid/content/ComponentName;)Ljava/lang/String;
    .locals 3

    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1d

    if-lt v1, v2, :cond_0

    const v1, 0x100c0280

    goto :goto_0

    :cond_0
    const v1, 0xc0280

    :goto_0
    invoke-virtual {v0, p1, v1}, Landroid/content/pm/PackageManager;->getActivityInfo(Landroid/content/ComponentName;I)Landroid/content/pm/ActivityInfo;

    move-result-object p1

    iget-object v0, p1, Landroid/content/pm/ActivityInfo;->parentActivityName:Ljava/lang/String;

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object p1, p1, Landroid/content/pm/ActivityInfo;->metaData:Landroid/os/Bundle;

    const/4 v0, 0x0

    if-nez p1, :cond_2

    return-object v0

    :cond_2
    const-string v1, "android.support.PARENT_ACTIVITY"

    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_3

    return-object v0

    :cond_3
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x2e

    if-ne v0, v1, :cond_4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_4
    return-object p1
.end method

.method public static E(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    const-string v0, "tableName"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "triggerType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "`room_table_modification_trigger_"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x5f

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x60

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final G(Lh11;)Lh11;
    .locals 1

    sget-object v0, LVy0;->a:LVy0;

    new-instance v0, LQy0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final H(Llk2;LtI0;)Llk2;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "origin"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lgw2;->x(LtI0;)LtI0;

    move-result-object p1

    invoke-static {p0, p1}, Lgw2;->i0(Llk2;LtI0;)Llk2;

    move-result-object p0

    return-object p0
.end method

.method public static I(LzF0;)LGF0;
    .locals 2

    const-string v0, "type"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LGF0;

    sget-object v1, LIF0;->a:LIF0;

    invoke-direct {v0, v1, p0}, LGF0;-><init>(LIF0;LzF0;)V

    return-object v0
.end method

.method public static final K(LL31;)V
    .locals 2

    sget-object p0, LT80;->p:LR80;

    const-string v0, "MEMBER_KIND"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p0, LWY0;->c:Lv10;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWY0;

    iget-object v1, v1, LWY0;->a:Lw2;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static final L(LL31;)V
    .locals 2

    sget-object p0, LT80;->e:LR80;

    const-string v0, "MODALITY"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p0, LM01;->c:Lv10;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LM01;

    iget-object v1, v1, LM01;->a:Lw2;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static M(LnI0;Ljava/lang/annotation/Annotation;)V
    .locals 3

    invoke-static {p1}, Ls81;->B(Ljava/lang/annotation/Annotation;)LXD0;

    move-result-object v0

    invoke-static {v0}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v1

    new-instance v2, LbF1;

    invoke-direct {v2, p1}, LbF1;-><init>(Ljava/lang/annotation/Annotation;)V

    invoke-interface {p0, v1, v2}, LnI0;->L(Lkx;LbF1;)LlI0;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-static {p0, p1, v0}, Lgw2;->N(LlI0;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V

    :cond_0
    return-void
.end method

.method public static N(LlI0;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V
    .locals 8

    invoke-virtual {p2}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    move-result-object p2

    invoke-static {p2}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object p2

    :catch_0
    :goto_0
    invoke-virtual {p2}, Li1;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-virtual {p2}, Li1;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Method;

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-class v3, Ljava/lang/Class;

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    check-cast v1, Ljava/lang/Class;

    invoke-static {v1}, Lgw2;->i(Ljava/lang/Class;)Lnx;

    move-result-object v1

    invoke-interface {p0, v0, v1}, LlI0;->m(Lo41;Lnx;)V

    goto :goto_0

    :cond_0
    sget-object v4, LFF1;->a:Ljava/util/Set;

    invoke-interface {v4, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {p0, v0, v1}, LlI0;->B(Lo41;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    sget-object v4, LcF1;->a:Ljava/util/List;

    const-class v4, Ljava/lang/Enum;

    invoke-virtual {v4, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual {v2}, Ljava/lang/Class;->isEnum()Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, Ljava/lang/Class;->getEnclosingClass()Ljava/lang/Class;

    move-result-object v2

    :goto_1
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v2

    check-cast v1, Ljava/lang/Enum;

    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v1

    invoke-interface {p0, v0, v2, v1}, LlI0;->q(Lo41;Lkx;Lo41;)V

    goto :goto_0

    :cond_3
    const-class v4, Ljava/lang/annotation/Annotation;

    invoke-virtual {v4, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-virtual {v2}, Ljava/lang/Class;->getInterfaces()[Ljava/lang/Class;

    move-result-object v2

    const-string v3, "getInterfaces(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, Lli;->J0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Class;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v3

    invoke-interface {p0, v3, v0}, LlI0;->u(Lkx;Lo41;)LlI0;

    move-result-object v0

    if-nez v0, :cond_4

    goto/16 :goto_0

    :cond_4
    check-cast v1, Ljava/lang/annotation/Annotation;

    invoke-static {v0, v1, v2}, Lgw2;->N(LlI0;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V

    goto/16 :goto_0

    :cond_5
    invoke-virtual {v2}, Ljava/lang/Class;->isArray()Z

    move-result v5

    if-eqz v5, :cond_c

    invoke-interface {p0, v0}, LlI0;->o(Lo41;)LmI0;

    move-result-object v0

    if-nez v0, :cond_6

    goto/16 :goto_0

    :cond_6
    invoke-virtual {v2}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->isEnum()Z

    move-result v5

    const/4 v6, 0x0

    if-eqz v5, :cond_7

    invoke-static {v2}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v2

    check-cast v1, [Ljava/lang/Object;

    array-length v3, v1

    :goto_2
    if-ge v6, v3, :cond_b

    aget-object v4, v1, v6

    const-string v5, "null cannot be cast to non-null type kotlin.Enum<*>"

    invoke-static {v4, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Enum;

    invoke-virtual {v4}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v4

    invoke-interface {v0, v2, v4}, LmI0;->E(Lkx;Lo41;)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_7
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    check-cast v1, [Ljava/lang/Object;

    array-length v2, v1

    :goto_3
    if-ge v6, v2, :cond_b

    aget-object v3, v1, v6

    const-string v4, "null cannot be cast to non-null type java.lang.Class<*>"

    invoke-static {v3, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/lang/Class;

    invoke-static {v3}, Lgw2;->i(Ljava/lang/Class;)Lnx;

    move-result-object v3

    invoke-interface {v0, v3}, LmI0;->M(Lnx;)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_3

    :cond_8
    invoke-virtual {v4, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_a

    check-cast v1, [Ljava/lang/Object;

    array-length v3, v1

    :goto_4
    if-ge v6, v3, :cond_b

    aget-object v4, v1, v6

    invoke-static {v2}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v5

    invoke-interface {v0, v5}, LmI0;->t(Lkx;)LlI0;

    move-result-object v5

    if-nez v5, :cond_9

    goto :goto_5

    :cond_9
    const-string v7, "null cannot be cast to non-null type kotlin.Annotation"

    invoke-static {v4, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/annotation/Annotation;

    invoke-static {v5, v4, v2}, Lgw2;->N(LlI0;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V

    :goto_5
    add-int/lit8 v6, v6, 0x1

    goto :goto_4

    :cond_a
    check-cast v1, [Ljava/lang/Object;

    array-length v2, v1

    :goto_6
    if-ge v6, v2, :cond_b

    aget-object v3, v1, v6

    invoke-interface {v0, v3}, LmI0;->D(Ljava/lang/Object;)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_6

    :cond_b
    invoke-interface {v0}, LmI0;->a()V

    goto/16 :goto_0

    :cond_c
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Unsupported annotation argument value ("

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, "): "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_d
    invoke-interface {p0}, LlI0;->a()V

    return-void
.end method

.method public static final O(Lw2;)V
    .locals 2

    sget v0, LL80;->b:I

    iget v0, p0, Lw2;->b:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    iget v0, p0, Lw2;->c:I

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    const-string v0, "BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but "

    const-string v1, " was passed"

    invoke-static {v0, p0, v1}, LLz;->i(Ljava/lang/String;Lw2;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final P(LO31;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 3

    invoke-virtual {p0, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    instance-of v2, v0, LP31;

    if-eqz v2, :cond_2

    check-cast v0, LP31;

    invoke-virtual {v0, p2}, LP31;->l(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-virtual {v0}, LP31;->g()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0, p1}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return p2

    :cond_2
    invoke-virtual {v0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    invoke-virtual {p0, p1}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p0, 0x1

    return p0

    :cond_3
    return v1
.end method

.method public static final Q(LjW1;ILjava/lang/Object;)V
    .locals 2

    invoke-virtual {p0, p1}, LjW1;->h(I)I

    move-result p1

    iget-object p0, p0, LjW1;->c:[Ljava/lang/Object;

    aget-object v0, p0, p1

    sget-object v1, LWB;->a:LZ81;

    aput-object v1, p0, p1

    if-ne p2, v0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "Slot table is out of sync (expected "

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ", got "

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p1, 0x29

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LgC;->a(Ljava/lang/String;)V

    return-void
.end method

.method public static final R(LO31;Ljava/lang/Object;)V
    .locals 13

    iget-object v0, p0, LO31;->a:[J

    array-length v1, v0

    add-int/lit8 v1, v1, -0x2

    if-ltz v1, :cond_5

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    aget-wide v4, v0, v3

    not-long v6, v4

    const/4 v8, 0x7

    shl-long/2addr v6, v8

    and-long/2addr v6, v4

    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v6, v8

    cmp-long v6, v6, v8

    if-eqz v6, :cond_4

    sub-int v6, v3, v1

    not-int v6, v6

    ushr-int/lit8 v6, v6, 0x1f

    const/16 v7, 0x8

    rsub-int/lit8 v6, v6, 0x8

    move v8, v2

    :goto_1
    if-ge v8, v6, :cond_3

    const-wide/16 v9, 0xff

    and-long/2addr v9, v4

    const-wide/16 v11, 0x80

    cmp-long v9, v9, v11

    if-gez v9, :cond_2

    shl-int/lit8 v9, v3, 0x3

    add-int/2addr v9, v8

    iget-object v10, p0, LO31;->b:[Ljava/lang/Object;

    aget-object v10, v10, v9

    iget-object v10, p0, LO31;->c:[Ljava/lang/Object;

    aget-object v10, v10, v9

    instance-of v11, v10, LP31;

    if-eqz v11, :cond_0

    const-string v11, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>"

    invoke-static {v10, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v10, LP31;

    invoke-virtual {v10, p1}, LP31;->l(Ljava/lang/Object;)Z

    invoke-virtual {v10}, LP31;->g()Z

    move-result v10

    goto :goto_2

    :cond_0
    if-ne v10, p1, :cond_1

    const/4 v10, 0x1

    goto :goto_2

    :cond_1
    move v10, v2

    :goto_2
    if-eqz v10, :cond_2

    invoke-virtual {p0, v9}, LO31;->l(I)Ljava/lang/Object;

    :cond_2
    shr-long/2addr v4, v7

    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_3
    if-ne v6, v7, :cond_5

    :cond_4
    if-eq v3, v1, :cond_5

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_5
    return-void
.end method

.method public static final S(LF92;LbJ0;)LF92;
    .locals 30

    move-object/from16 v0, p0

    new-instance v1, LF92;

    iget-object v2, v0, LF92;->a:LPX1;

    sget-object v3, LQX1;->d:LD82;

    iget-object v3, v2, LPX1;->a:LD82;

    sget-object v4, LC82;->a:LC82;

    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    :goto_0
    move-object v5, v3

    goto :goto_1

    :cond_0
    sget-object v3, LQX1;->d:LD82;

    goto :goto_0

    :goto_1
    iget-wide v3, v2, LPX1;->b:J

    sget-object v6, LM92;->b:[LN92;

    const-wide v24, 0xff00000000L

    and-long v6, v3, v24

    const-wide/16 v26, 0x0

    cmp-long v6, v6, v26

    if-nez v6, :cond_1

    sget-wide v3, LQX1;->a:J

    :cond_1
    move-wide v6, v3

    iget-object v3, v2, LPX1;->c:Loc0;

    if-nez v3, :cond_2

    sget-object v3, Loc0;->e:Loc0;

    :cond_2
    move-object v8, v3

    iget-object v3, v2, LPX1;->d:Lhc0;

    if-eqz v3, :cond_3

    iget v3, v3, Lhc0;->a:I

    goto :goto_2

    :cond_3
    const/4 v3, 0x0

    :goto_2
    new-instance v9, Lhc0;

    invoke-direct {v9, v3}, Lhc0;-><init>(I)V

    iget-object v3, v2, LPX1;->e:Lic0;

    if-eqz v3, :cond_4

    iget v3, v3, Lic0;->a:I

    goto :goto_3

    :cond_4
    const v3, 0xffff

    :goto_3
    new-instance v10, Lic0;

    invoke-direct {v10, v3}, Lic0;-><init>(I)V

    iget-object v3, v2, LPX1;->f:LIb0;

    if-nez v3, :cond_5

    sget-object v3, LIb0;->a:LnO;

    :cond_5
    move-object v11, v3

    iget-object v3, v2, LPX1;->g:Ljava/lang/String;

    if-nez v3, :cond_6

    const-string v3, ""

    :cond_6
    move-object v12, v3

    iget-wide v3, v2, LPX1;->h:J

    and-long v13, v3, v24

    cmp-long v13, v13, v26

    if-nez v13, :cond_7

    sget-wide v3, LQX1;->b:J

    :cond_7
    move-wide v13, v3

    iget-object v3, v2, LPX1;->i:LUm;

    const/4 v4, 0x0

    if-eqz v3, :cond_8

    iget v3, v3, LUm;->a:F

    goto :goto_4

    :cond_8
    move v3, v4

    :goto_4
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    move-result v15

    if-eqz v15, :cond_9

    goto :goto_5

    :cond_9
    move v4, v3

    :goto_5
    new-instance v15, LUm;

    invoke-direct {v15, v4}, LUm;-><init>(F)V

    iget-object v3, v2, LPX1;->j:LE82;

    if-nez v3, :cond_a

    sget-object v3, LE82;->c:LE82;

    :cond_a
    move-object/from16 v16, v3

    iget-object v3, v2, LPX1;->k:LJQ0;

    if-nez v3, :cond_b

    sget-object v3, LJQ0;->c:LJQ0;

    sget-object v3, Luo1;->a:LHS;

    invoke-virtual {v3}, LHS;->C()LJQ0;

    move-result-object v3

    :cond_b
    move-object/from16 v17, v3

    iget-wide v3, v2, LPX1;->l:J

    const-wide/16 v18, 0x10

    cmp-long v18, v3, v18

    if-eqz v18, :cond_c

    :goto_6
    move-wide/from16 v18, v3

    goto :goto_7

    :cond_c
    sget-wide v3, LQX1;->c:J

    goto :goto_6

    :goto_7
    iget-object v3, v2, LPX1;->m:Lv72;

    if-nez v3, :cond_d

    sget-object v3, Lv72;->b:Lv72;

    :cond_d
    move-object/from16 v20, v3

    iget-object v3, v2, LPX1;->n:LsS1;

    if-nez v3, :cond_e

    sget-object v3, LsS1;->d:LsS1;

    :cond_e
    move-object/from16 v21, v3

    iget-object v3, v2, LPX1;->o:LQo1;

    iget-object v2, v2, LPX1;->p:LJW;

    if-nez v2, :cond_f

    sget-object v2, LG70;->a:LG70;

    :cond_f
    move-object/from16 v23, v2

    new-instance v4, LPX1;

    move-object/from16 v22, v3

    invoke-direct/range {v4 .. v23}, LPX1;-><init>(LD82;JLoc0;Lhc0;Lic0;LIb0;Ljava/lang/String;JLUm;LE82;LJQ0;JLv72;LsS1;LQo1;LJW;)V

    iget-object v2, v0, LF92;->b:Lql1;

    sget v3, Lrl1;->b:I

    new-instance v5, Lql1;

    iget v3, v2, Lql1;->a:I

    const/4 v6, 0x5

    if-nez v3, :cond_10

    move v3, v6

    :cond_10
    iget v7, v2, Lql1;->b:I

    const/4 v8, 0x3

    const/4 v9, 0x1

    if-ne v7, v8, :cond_13

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    if-eqz v7, :cond_12

    if-ne v7, v9, :cond_11

    :goto_8
    move v7, v6

    goto :goto_9

    :cond_11
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_12
    const/4 v6, 0x4

    goto :goto_8

    :cond_13
    if-nez v7, :cond_16

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    if-eqz v6, :cond_15

    if-ne v6, v9, :cond_14

    const/4 v6, 0x2

    goto :goto_8

    :cond_14
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_15
    move v7, v9

    :cond_16
    :goto_9
    iget-wide v10, v2, Lql1;->c:J

    and-long v12, v10, v24

    cmp-long v6, v12, v26

    if-nez v6, :cond_17

    sget-wide v10, Lrl1;->a:J

    :cond_17
    iget-object v6, v2, Lql1;->d:LF82;

    if-nez v6, :cond_18

    sget-object v6, LF82;->c:LF82;

    :cond_18
    move-wide/from16 v28, v10

    move v10, v9

    move-wide/from16 v8, v28

    iget-object v11, v2, Lql1;->e:LBo1;

    iget-object v12, v2, Lql1;->f:LrO0;

    iget v13, v2, Lql1;->g:I

    if-nez v13, :cond_19

    sget v13, LmO0;->b:I

    :cond_19
    iget v14, v2, Lql1;->h:I

    if-nez v14, :cond_1a

    move v14, v10

    :cond_1a
    iget-object v2, v2, Lql1;->i:Ln92;

    if-nez v2, :cond_1b

    sget-object v2, Ln92;->c:Ln92;

    :cond_1b
    move-object v15, v2

    move-object v10, v6

    move v6, v3

    invoke-direct/range {v5 .. v15}, Lql1;-><init>(IIJLF82;LBo1;LrO0;IILn92;)V

    iget-object v0, v0, LF92;->c:LVo1;

    invoke-direct {v1, v4, v5, v0}, LF92;-><init>(LPX1;Lql1;LVo1;)V

    return-object v1
.end method

.method public static W(Lyx;LaJ1;LaJ1;)Z
    .locals 7

    invoke-interface {p0, p1}, Lyx;->K(LxI0;)I

    move-result v0

    invoke-interface {p0, p2}, Lyx;->K(LxI0;)I

    move-result v1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_6

    invoke-interface {p0, p1}, Lyx;->m0(LxI0;)Z

    move-result v0

    invoke-interface {p0, p2}, Lyx;->m0(LxI0;)Z

    move-result v1

    if-ne v0, v1, :cond_6

    invoke-interface {p0, p1}, Lyx;->q(LaJ1;)Z

    move-result v0

    invoke-interface {p0, p2}, Lyx;->q(LaJ1;)Z

    move-result v1

    if-ne v0, v1, :cond_6

    invoke-interface {p0, p1}, Lyx;->S(LaJ1;)Lig2;

    move-result-object v0

    invoke-interface {p0, p2}, Lyx;->S(LaJ1;)Lig2;

    move-result-object v1

    invoke-interface {p0, v0, v1}, Lyx;->b0(Ljg2;Ljg2;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_2

    :cond_0
    invoke-interface {p0, p1, p2}, Lyx;->a0(LaJ1;LaJ1;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {p0, p1}, Lyx;->K(LxI0;)I

    move-result v0

    move v1, v2

    :goto_0
    if-ge v1, v0, :cond_5

    invoke-interface {p0, p1, v1}, Lyx;->H(LxI0;I)LIg2;

    move-result-object v3

    invoke-interface {p0, p2, v1}, Lyx;->H(LxI0;I)LIg2;

    move-result-object v4

    invoke-interface {p0, v3}, Lyx;->d0(LIg2;)Z

    move-result v5

    invoke-interface {p0, v4}, Lyx;->d0(LIg2;)Z

    move-result v6

    if-eq v5, v6, :cond_2

    goto :goto_2

    :cond_2
    invoke-interface {p0, v3}, Lyx;->d0(LIg2;)Z

    move-result v5

    if-nez v5, :cond_4

    invoke-interface {p0, v3}, Lyx;->T(LIg2;)LWg2;

    move-result-object v5

    invoke-interface {p0, v4}, Lyx;->T(LIg2;)LWg2;

    move-result-object v6

    if-eq v5, v6, :cond_3

    goto :goto_2

    :cond_3
    invoke-interface {p0, v3}, Lyx;->r(LIg2;)Llk2;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {p0, v4}, Lyx;->r(LIg2;)Llk2;

    move-result-object v4

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p0, v3, v4}, Lgw2;->Y(Lyx;LxI0;LxI0;)Z

    move-result v3

    if-nez v3, :cond_4

    goto :goto_2

    :cond_4
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_5
    :goto_1
    const/4 p0, 0x1

    return p0

    :cond_6
    :goto_2
    return v2
.end method

.method public static X(Lyx;LxI0;LxI0;)Z
    .locals 1

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "a"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "b"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, p1, p2}, Lgw2;->Y(Lyx;LxI0;LxI0;)Z

    move-result p0

    return p0
.end method

.method public static Y(Lyx;LxI0;LxI0;)Z
    .locals 2

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p0, p1}, Lyx;->E(LxI0;)LKU1;

    move-result-object v0

    invoke-interface {p0, p2}, Lyx;->E(LxI0;)LKU1;

    move-result-object v1

    if-eqz v0, :cond_1

    if-eqz v1, :cond_1

    invoke-static {p0, v0, v1}, Lgw2;->W(Lyx;LaJ1;LaJ1;)Z

    move-result p0

    return p0

    :cond_1
    invoke-interface {p0, p1}, Lyx;->e0(LxI0;)LW80;

    move-result-object p1

    invoke-interface {p0, p2}, Lyx;->e0(LxI0;)LW80;

    move-result-object p2

    if-eqz p1, :cond_2

    if-eqz p2, :cond_2

    invoke-interface {p0, p1}, Lyx;->O(LW80;)LKU1;

    move-result-object v0

    invoke-interface {p0, p2}, Lyx;->O(LW80;)LKU1;

    move-result-object v1

    invoke-static {p0, v0, v1}, Lgw2;->W(Lyx;LaJ1;LaJ1;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0, p1}, Lyx;->z(LW80;)LKU1;

    move-result-object p1

    invoke-interface {p0, p2}, Lyx;->z(LW80;)LKU1;

    move-result-object p2

    invoke-static {p0, p1, p2}, Lgw2;->W(Lyx;LaJ1;LaJ1;)Z

    move-result p0

    if-eqz p0, :cond_2

    :goto_0
    const/4 p0, 0x1

    return p0

    :cond_2
    const/4 p0, 0x0

    return p0
.end method

.method public static final Z(Ljava/lang/String;)LZq1;
    .locals 1

    const-string v0, "name"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LZq1;

    invoke-direct {v0, p0}, LZq1;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public static synthetic a(I)V
    .locals 7

    const/4 v0, 0x4

    if-eq p0, v0, :cond_0

    const-string v1, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    goto :goto_0

    :cond_0
    const-string v1, "@NotNull method %s.%s must not return null"

    :goto_0
    const/4 v2, 0x2

    if-eq p0, v0, :cond_1

    const/4 v3, 0x3

    goto :goto_1

    :cond_1
    move v3, v2

    :goto_1
    new-array v3, v3, [Ljava/lang/Object;

    const-string v4, "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor"

    const/4 v5, 0x0

    packed-switch p0, :pswitch_data_0

    :pswitch_0
    const-string v6, "typeParameters"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_1
    aput-object v4, v3, v5

    goto :goto_2

    :pswitch_2
    const-string v6, "result"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_3
    const-string v6, "newContainingDeclaration"

    aput-object v6, v3, v5

    goto :goto_2

    :pswitch_4
    const-string v6, "originalSubstitution"

    aput-object v6, v3, v5

    :goto_2
    const-string v5, "substituteTypeParameters"

    const/4 v6, 0x1

    if-eq p0, v0, :cond_2

    aput-object v4, v3, v6

    goto :goto_3

    :cond_2
    aput-object v5, v3, v6

    :goto_3
    if-eq p0, v0, :cond_3

    aput-object v5, v3, v2

    :cond_3
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    if-eq p0, v0, :cond_4

    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    goto :goto_4

    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :goto_4
    throw p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_2
    .end packed-switch
.end method

.method public static final a0(Ljava/lang/String;)LZq1;
    .locals 1

    const-string v0, "name"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LZq1;

    invoke-direct {v0, p0}, LZq1;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public static final b(IJLXB;LxV1;Lkotlin/jvm/functions/Function2;)V
    .locals 16

    move-wide/from16 v2, p1

    move-object/from16 v1, p4

    move-object/from16 v7, p3

    check-cast v7, LfC;

    const v0, 0x5af55f46

    invoke-virtual {v7, v0}, LfC;->a0(I)LfC;

    invoke-virtual {v7, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p0, v0

    invoke-virtual {v7, v2, v3}, LfC;->e(J)Z

    move-result v4

    if-eqz v4, :cond_1

    const/16 v4, 0x20

    goto :goto_1

    :cond_1
    const/16 v4, 0x10

    :goto_1
    or-int/2addr v0, v4

    move-object/from16 v4, p5

    invoke-virtual {v7, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x100

    goto :goto_2

    :cond_2
    const/16 v5, 0x80

    :goto_2
    or-int/2addr v0, v5

    and-int/lit16 v5, v0, 0x93

    const/16 v6, 0x92

    if-ne v5, v6, :cond_4

    invoke-virtual {v7}, LfC;->A()Z

    move-result v5

    if-nez v5, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v7}, LfC;->R()V

    goto/16 :goto_e

    :cond_4
    :goto_3
    instance-of v5, v1, LwV1;

    const/16 v6, 0xa

    const/4 v8, 0x0

    if-eqz v5, :cond_5

    const v5, -0x45f2ce04

    invoke-virtual {v7, v5}, LfC;->Z(I)V

    invoke-virtual {v7, v8}, LfC;->p(Z)V

    new-instance v5, LJV;

    invoke-direct {v5, v2, v3}, LJV;-><init>(J)V

    invoke-static {v5}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/util/Collection;

    goto/16 :goto_c

    :cond_5
    instance-of v5, v1, LvV1;

    if-eqz v5, :cond_15

    const v5, -0x45f2c76c

    invoke-virtual {v7, v5}, LfC;->Z(I)V

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v9, 0x1f

    const-string v10, "appWidgetMaxWidth"

    const-string v11, "appWidgetMinWidth"

    const-string v12, "appWidgetMaxHeight"

    const-string v13, "appWidgetMinHeight"

    if-lt v5, v9, :cond_d

    const v5, -0x7865729c

    invoke-virtual {v7, v5}, LfC;->Z(I)V

    sget-object v5, LSC;->a:LYC;

    invoke-virtual {v7, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/os/Bundle;

    const v9, -0x45f2ba68

    invoke-virtual {v7, v9}, LfC;->Z(I)V

    invoke-virtual {v7, v2, v3}, LfC;->e(J)Z

    move-result v9

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v9, :cond_6

    sget-object v9, LWB;->a:LZ81;

    if-ne v14, v9, :cond_7

    :cond_6
    new-instance v14, LqV1;

    invoke-direct {v14, v2, v3}, LqV1;-><init>(J)V

    invoke-virtual {v7, v14}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v14, Lte0;

    invoke-virtual {v7, v8}, LfC;->p(Z)V

    const-string v9, "appWidgetSizes"

    invoke-virtual {v5, v9}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v9

    if-eqz v9, :cond_9

    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    move-result v15

    if-eqz v15, :cond_8

    goto :goto_5

    :cond_8
    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v9, v6}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v10

    invoke-direct {v5, v10}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_4
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_c

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroid/util/SizeF;

    invoke-virtual {v10}, Landroid/util/SizeF;->getWidth()F

    move-result v11

    invoke-virtual {v10}, Landroid/util/SizeF;->getHeight()F

    move-result v10

    invoke-static {v11, v10}, Lrh0;->b(FF)J

    move-result-wide v10

    new-instance v12, LJV;

    invoke-direct {v12, v10, v11}, LJV;-><init>(J)V

    invoke-virtual {v5, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_9
    :goto_5
    invoke-virtual {v5, v13, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v9

    invoke-virtual {v5, v12, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v12

    invoke-virtual {v5, v11, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v11

    invoke-virtual {v5, v10, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v5

    if-eqz v9, :cond_b

    if-eqz v12, :cond_b

    if-eqz v11, :cond_b

    if-nez v5, :cond_a

    goto :goto_6

    :cond_a
    int-to-float v10, v11

    int-to-float v11, v12

    invoke-static {v10, v11}, Lrh0;->b(FF)J

    move-result-wide v10

    new-instance v12, LJV;

    invoke-direct {v12, v10, v11}, LJV;-><init>(J)V

    int-to-float v5, v5

    int-to-float v9, v9

    invoke-static {v5, v9}, Lrh0;->b(FF)J

    move-result-wide v9

    new-instance v5, LJV;

    invoke-direct {v5, v9, v10}, LJV;-><init>(J)V

    filled-new-array {v12, v5}, [LJV;

    move-result-object v5

    invoke-static {v5}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    goto :goto_7

    :cond_b
    :goto_6
    invoke-interface {v14}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    :cond_c
    :goto_7
    invoke-virtual {v7, v8}, LfC;->p(Z)V

    goto :goto_b

    :cond_d
    const v5, -0x78641c47

    invoke-virtual {v7, v5}, LfC;->Z(I)V

    sget-object v5, LSC;->a:LYC;

    invoke-virtual {v7, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/os/Bundle;

    invoke-virtual {v5, v13, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v9

    invoke-virtual {v5, v10, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v10

    const/4 v13, 0x0

    if-eqz v9, :cond_f

    if-nez v10, :cond_e

    goto :goto_8

    :cond_e
    int-to-float v10, v10

    int-to-float v9, v9

    invoke-static {v10, v9}, Lrh0;->b(FF)J

    move-result-wide v9

    new-instance v14, LJV;

    invoke-direct {v14, v9, v10}, LJV;-><init>(J)V

    goto :goto_9

    :cond_f
    :goto_8
    move-object v14, v13

    :goto_9
    invoke-virtual {v5, v12, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v9

    invoke-virtual {v5, v11, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v5

    if-eqz v9, :cond_11

    if-nez v5, :cond_10

    goto :goto_a

    :cond_10
    int-to-float v5, v5

    int-to-float v9, v9

    invoke-static {v5, v9}, Lrh0;->b(FF)J

    move-result-wide v9

    new-instance v13, LJV;

    invoke-direct {v13, v9, v10}, LJV;-><init>(J)V

    :cond_11
    :goto_a
    filled-new-array {v14, v13}, [LJV;

    move-result-object v5

    invoke-static {v5}, Lli;->u0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_12

    new-instance v5, LJV;

    invoke-direct {v5, v2, v3}, LJV;-><init>(J)V

    invoke-static {v5}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    :cond_12
    check-cast v5, Ljava/util/List;

    invoke-virtual {v7, v8}, LfC;->p(Z)V

    :goto_b
    invoke-virtual {v7, v8}, LfC;->p(Z)V

    check-cast v5, Ljava/util/Collection;

    :goto_c
    check-cast v5, Ljava/lang/Iterable;

    invoke-static {v5}, Ltz;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    new-instance v10, Ljava/util/ArrayList;

    invoke-static {v5, v6}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v10, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_d
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_13

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LJV;

    iget-wide v5, v5, LJV;->a:J

    shl-int/lit8 v8, v0, 0x3

    and-int/lit8 v8, v8, 0x70

    and-int/lit16 v9, v0, 0x380

    or-int/2addr v8, v9

    move-object v9, v4

    move v4, v8

    move-object v8, v1

    invoke-static/range {v4 .. v9}, Lgw2;->d(IJLXB;LxV1;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTi2;->a:LTi2;

    invoke-virtual {v10, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, p4

    move-object/from16 v4, p5

    goto :goto_d

    :cond_13
    :goto_e
    invoke-virtual {v7}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_14

    new-instance v0, LpV1;

    move/from16 v5, p0

    move-object/from16 v1, p4

    move-object/from16 v4, p5

    invoke-direct/range {v0 .. v5}, LpV1;-><init>(LxV1;JLkotlin/jvm/functions/Function2;I)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_14
    return-void

    :cond_15
    const v0, -0x45f46993

    invoke-virtual {v7, v0}, LfC;->Z(I)V

    invoke-virtual {v7, v8}, LfC;->p(Z)V

    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0
.end method

.method public static b0(Ljava/util/List;LOg2;LlM;Ljava/util/ArrayList;)LQg2;
    .locals 1

    const/4 v0, 0x0

    if-eqz p1, :cond_3

    if-eqz p2, :cond_2

    if-eqz p3, :cond_1

    invoke-static {p0, p1, p2, p3, v0}, Lgw2;->c0(Ljava/util/List;LOg2;LlM;Ljava/util/List;[Z)LQg2;

    move-result-object p0

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/AssertionError;

    const-string p1, "Substitution failed"

    invoke-direct {p0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p0

    :cond_1
    const/4 p0, 0x3

    invoke-static {p0}, Lgw2;->a(I)V

    throw v0

    :cond_2
    const/4 p0, 0x2

    invoke-static {p0}, Lgw2;->a(I)V

    throw v0

    :cond_3
    const/4 p0, 0x1

    invoke-static {p0}, Lgw2;->a(I)V

    throw v0
.end method

.method public static final c(Lte0;Lh11;ZLqq0;LwB;LXB;II)V
    .locals 27

    move-object/from16 v5, p4

    move/from16 v6, p6

    move-object/from16 v0, p5

    check-cast v0, LfC;

    const v1, -0x441f35f2

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, v6, 0x6

    move-object/from16 v12, p0

    if-nez v1, :cond_1

    invoke-virtual {v0, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v6

    goto :goto_1

    :cond_1
    move v1, v6

    :goto_1
    and-int/lit8 v4, p7, 0x2

    if-eqz v4, :cond_3

    or-int/lit8 v1, v1, 0x30

    :cond_2
    move-object/from16 v7, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v7, v6, 0x30

    if-nez v7, :cond_2

    move-object/from16 v7, p1

    invoke-virtual {v0, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_4

    const/16 v8, 0x20

    goto :goto_2

    :cond_4
    const/16 v8, 0x10

    :goto_2
    or-int/2addr v1, v8

    :goto_3
    and-int/lit8 v8, p7, 0x4

    if-eqz v8, :cond_6

    or-int/lit16 v1, v1, 0x180

    :cond_5
    move/from16 v9, p2

    goto :goto_5

    :cond_6
    and-int/lit16 v9, v6, 0x180

    if-nez v9, :cond_5

    move/from16 v9, p2

    invoke-virtual {v0, v9}, LfC;->g(Z)Z

    move-result v10

    if-eqz v10, :cond_7

    const/16 v10, 0x100

    goto :goto_4

    :cond_7
    const/16 v10, 0x80

    :goto_4
    or-int/2addr v1, v10

    :goto_5
    and-int/lit16 v10, v6, 0xc00

    if-nez v10, :cond_8

    or-int/lit16 v1, v1, 0x400

    :cond_8
    or-int/lit16 v1, v1, 0x6000

    const/high16 v10, 0x30000

    and-int/2addr v10, v6

    if-nez v10, :cond_a

    invoke-virtual {v0, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_9

    const/high16 v10, 0x20000

    goto :goto_6

    :cond_9
    const/high16 v10, 0x10000

    :goto_6
    or-int/2addr v1, v10

    :cond_a
    const v10, 0x12493

    and-int/2addr v10, v1

    const v11, 0x12492

    if-ne v10, v11, :cond_c

    invoke-virtual {v0}, LfC;->A()Z

    move-result v10

    if-nez v10, :cond_b

    goto :goto_7

    :cond_b
    invoke-virtual {v0}, LfC;->R()V

    move-object/from16 v4, p3

    move-object v2, v7

    move v3, v9

    goto/16 :goto_12

    :cond_c
    :goto_7
    invoke-virtual {v0}, LfC;->T()V

    and-int/lit8 v10, v6, 0x1

    const/4 v14, 0x0

    if-eqz v10, :cond_e

    invoke-virtual {v0}, LfC;->y()Z

    move-result v10

    if-eqz v10, :cond_d

    goto :goto_9

    :cond_d
    invoke-virtual {v0}, LfC;->R()V

    and-int/lit16 v1, v1, -0x1c01

    move v2, v1

    move-object v4, v7

    move-object/from16 v1, p3

    :goto_8
    move v10, v9

    goto/16 :goto_e

    :cond_e
    :goto_9
    if-eqz v4, :cond_f

    sget-object v4, Le11;->a:Le11;

    goto :goto_a

    :cond_f
    move-object v4, v7

    :goto_a
    if-eqz v8, :cond_10

    const/4 v9, 0x1

    :cond_10
    const v7, -0x5a939695

    invoke-virtual {v0, v7}, LfC;->Y(I)V

    sget-object v7, LIE;->a:LYC;

    invoke-virtual {v0, v7}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lzz;

    iget-wide v7, v7, Lzz;->a:J

    sget-object v10, LMz;->a:LD02;

    invoke-virtual {v0, v10}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LKz;

    iget-object v11, v10, LKz;->M:Lqq0;

    const v13, 0x3ec28f5c    # 0.38f

    if-nez v11, :cond_11

    new-instance v16, Lqq0;

    sget-wide v17, Lzz;->f:J

    invoke-static {v13, v7, v8}, Lzz;->b(FJ)J

    move-result-wide v23

    move-wide/from16 v21, v17

    move-wide/from16 v19, v7

    invoke-direct/range {v16 .. v24}, Lqq0;-><init>(JJJJ)V

    move-object/from16 v11, v16

    iput-object v11, v10, LKz;->M:Lqq0;

    :cond_11
    iget-wide v2, v11, Lqq0;->b:J

    invoke-static {v2, v3, v7, v8}, Lzz;->c(JJ)Z

    move-result v16

    if-eqz v16, :cond_12

    invoke-virtual {v0, v14}, LfC;->p(Z)V

    goto :goto_d

    :cond_12
    invoke-static {v13, v7, v8}, Lzz;->b(FJ)J

    move-result-wide v16

    iget-wide v14, v11, Lqq0;->a:J

    move-wide/from16 v18, v2

    iget-wide v2, v11, Lqq0;->c:J

    const-wide/16 v20, 0x10

    cmp-long v13, v7, v20

    if-eqz v13, :cond_13

    goto :goto_b

    :cond_13
    move-wide/from16 v7, v18

    :goto_b
    cmp-long v13, v16, v20

    if-eqz v13, :cond_14

    move-wide/from16 v25, v16

    goto :goto_c

    :cond_14
    iget-wide v10, v11, Lqq0;->d:J

    move-wide/from16 v25, v10

    :goto_c
    new-instance v18, Lqq0;

    move-wide/from16 v23, v2

    move-wide/from16 v21, v7

    move-wide/from16 v19, v14

    invoke-direct/range {v18 .. v26}, Lqq0;-><init>(JJJJ)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LfC;->p(Z)V

    move-object/from16 v11, v18

    :goto_d
    and-int/lit16 v1, v1, -0x1c01

    move v2, v1

    move-object v1, v11

    goto :goto_8

    :goto_e
    invoke-virtual {v0}, LfC;->q()V

    sget-object v3, LTx0;->a:LD02;

    sget-object v3, Lx01;->a:Lx01;

    invoke-interface {v4, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v3

    sget v7, Lsq0;->b:F

    invoke-static {v3, v7}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v3

    const/4 v8, 0x5

    invoke-static {v0, v8}, LgT1;->a(LXB;I)LAS1;

    move-result-object v8

    invoke-static {v3, v8}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v3

    if-eqz v10, :cond_15

    iget-wide v8, v1, Lqq0;->a:J

    goto :goto_f

    :cond_15
    iget-wide v8, v1, Lqq0;->c:J

    :goto_f
    sget-object v11, LeM;->d:Lcl0;

    invoke-static {v3, v8, v9, v11}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v3

    const/4 v8, 0x2

    int-to-float v8, v8

    div-float/2addr v7, v8

    const/16 v8, 0x36

    const/4 v9, 0x4

    invoke-static {v7, v0, v8, v9}, LjJ1;->a(FLXB;II)LHu0;

    move-result-object v9

    new-instance v11, LqJ1;

    const/4 v14, 0x0

    invoke-direct {v11, v14}, LqJ1;-><init>(I)V

    const/16 v13, 0x8

    const/4 v8, 0x0

    move-object v7, v3

    invoke-static/range {v7 .. v13}, Ls81;->p(Lh11;Ls31;LHu0;ZLqJ1;Lte0;I)Lh11;

    move-result-object v3

    sget-object v7, LyV0;->f:LDn;

    invoke-static {v14, v7}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v7

    iget-wide v8, v0, LfC;->T:J

    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v9

    invoke-static {v0, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    sget-object v11, LUB;->S8:LTB;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, LTB;->b:LQC;

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v12, v0, LfC;->S:Z

    if-eqz v12, :cond_16

    invoke-virtual {v0, v11}, LfC;->k(Lte0;)V

    goto :goto_10

    :cond_16
    invoke-virtual {v0}, LfC;->m0()V

    :goto_10
    sget-object v11, LTB;->f:LAb;

    invoke-static {v0, v7, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->e:LAb;

    invoke-static {v0, v9, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->g:LAb;

    iget-boolean v9, v0, LfC;->S:Z

    if-nez v9, :cond_17

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v9, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_18

    :cond_17
    invoke-static {v8, v0, v8, v7}, LLz;->s(ILfC;ILAb;)V

    :cond_18
    sget-object v7, LTB;->d:LAb;

    invoke-static {v0, v3, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    if-eqz v10, :cond_19

    iget-wide v7, v1, Lqq0;->b:J

    goto :goto_11

    :cond_19
    iget-wide v7, v1, Lqq0;->d:J

    :goto_11
    sget-object v3, LIE;->a:LYC;

    new-instance v9, Lzz;

    invoke-direct {v9, v7, v8}, Lzz;-><init>(J)V

    invoke-virtual {v3, v9}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v3

    shr-int/lit8 v2, v2, 0xc

    and-int/lit8 v2, v2, 0x70

    const/16 v7, 0x8

    or-int/2addr v2, v7

    invoke-static {v3, v5, v0, v2}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, LfC;->p(Z)V

    move-object v2, v4

    move v3, v10

    move-object v4, v1

    :goto_12
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v8

    if-eqz v8, :cond_1a

    new-instance v0, Lrq0;

    move-object/from16 v1, p0

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, Lrq0;-><init>(Lte0;Lh11;ZLqq0;LwB;II)V

    iput-object v0, v8, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1a
    return-void
.end method

.method public static c0(Ljava/util/List;LOg2;LlM;Ljava/util/List;[Z)LQg2;
    .locals 17

    move-object/from16 v0, p1

    move-object/from16 v1, p3

    const/4 v2, 0x6

    const/4 v3, 0x0

    if-eqz v0, :cond_b

    if-eqz p2, :cond_a

    if-eqz v1, :cond_9

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    invoke-interface/range {p0 .. p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    const/4 v7, 0x0

    move v13, v7

    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_0

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v15, v8

    check-cast v15, LEg2;

    invoke-interface {v15}, Lrd;->getAnnotations()LUd;

    move-result-object v9

    invoke-interface {v15}, LEg2;->p()Z

    move-result v10

    invoke-interface {v15}, LEg2;->s()LRl2;

    move-result-object v11

    invoke-interface {v15}, LlM;->getName()Lo41;

    move-result-object v12

    add-int/lit8 v16, v13, 0x1

    invoke-interface {v15}, LEg2;->F()LV02;

    move-result-object v14

    move-object/from16 v8, p2

    invoke-static/range {v8 .. v14}, LFg2;->J0(LlM;LUd;ZLRl2;Lo41;ILV02;)LFg2;

    move-result-object v9

    invoke-interface {v15}, Lzx;->o()Lig2;

    move-result-object v8

    new-instance v10, LIZ1;

    invoke-virtual {v9}, Lp2;->h()LKU1;

    move-result-object v11

    invoke-direct {v10, v11}, LIZ1;-><init>(LtI0;)V

    invoke-virtual {v4, v8, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v5, v15, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v1, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move/from16 v13, v16

    goto :goto_0

    :cond_0
    new-instance v1, LJZ1;

    const/4 v6, 0x1

    invoke-direct {v1, v4, v6}, LJZ1;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0, v1}, LQg2;->e(LOg2;LOg2;)LQg2;

    move-result-object v4

    new-instance v6, LEu;

    const/4 v8, 0x1

    invoke-direct {v6, v0, v8}, LEu;-><init>(LOg2;I)V

    invoke-static {v6, v1}, LQg2;->e(LOg2;LOg2;)LQg2;

    move-result-object v0

    invoke-interface/range {p0 .. p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_8

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LEg2;

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LFg2;

    invoke-interface {v6}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    const-string v10, "Type parameter descriptor is already initialized: "

    const/4 v11, 0x1

    if-eqz v9, :cond_6

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LtI0;

    invoke-virtual {v9}, LtI0;->r0()Lig2;

    move-result-object v12

    invoke-interface {v12}, Lig2;->c()Lzx;

    move-result-object v12

    instance-of v13, v12, LEg2;

    if-eqz v13, :cond_1

    check-cast v12, LEg2;

    const-string v13, "typeParameter"

    invoke-static {v12, v13}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v12, v3, v2}, LUv2;->N(LEg2;Lig2;I)Z

    move-result v12

    if-eqz v12, :cond_1

    move-object v12, v4

    goto :goto_3

    :cond_1
    move-object v12, v0

    :goto_3
    sget-object v13, LRl2;->e:LRl2;

    invoke-virtual {v12, v9, v13}, LQg2;->i(LtI0;LRl2;)LtI0;

    move-result-object v12

    if-nez v12, :cond_2

    return-object v3

    :cond_2
    if-eq v12, v9, :cond_3

    if-eqz p4, :cond_3

    aput-boolean v11, p4, v7

    :cond_3
    iget-boolean v9, v8, LFg2;->m:Z

    if-nez v9, :cond_5

    invoke-static {v12}, Lpe0;->C(LtI0;)Z

    move-result v9

    if-eqz v9, :cond_4

    goto :goto_2

    :cond_4
    iget-object v9, v8, LFg2;->l:Ljava/util/ArrayList;

    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8}, LFg2;->L0()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    iget-boolean v6, v8, LFg2;->m:Z

    if-nez v6, :cond_7

    iput-boolean v11, v8, LFg2;->m:Z

    goto/16 :goto_1

    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8}, LFg2;->L0()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    return-object v4

    :cond_9
    const/16 v0, 0x8

    invoke-static {v0}, Lgw2;->a(I)V

    throw v3

    :cond_a
    const/4 v0, 0x7

    invoke-static {v0}, Lgw2;->a(I)V

    throw v3

    :cond_b
    invoke-static {v2}, Lgw2;->a(I)V

    throw v3
.end method

.method public static final d(IJLXB;LxV1;Lkotlin/jvm/functions/Function2;)V
    .locals 7

    check-cast p3, LfC;

    const v0, -0x336c667

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p3, p1, p2}, LfC;->e(J)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p0

    and-int/lit8 v1, p0, 0x30

    if-nez v1, :cond_2

    and-int/lit8 v1, p0, 0x40

    invoke-virtual {p3, p4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    goto :goto_1

    :cond_1
    const/16 v1, 0x10

    :goto_1
    or-int/2addr v0, v1

    :cond_2
    invoke-virtual {p3, p5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    const/16 v1, 0x100

    goto :goto_2

    :cond_3
    const/16 v1, 0x80

    :goto_2
    or-int/2addr v0, v1

    and-int/lit16 v0, v0, 0x93

    const/16 v1, 0x92

    if-ne v0, v1, :cond_5

    invoke-virtual {p3}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p3}, LfC;->R()V

    goto :goto_4

    :cond_5
    :goto_3
    sget-object v0, LRC;->a:LD02;

    new-instance v1, LJV;

    invoke-direct {v1, p1, p2}, LJV;-><init>(J)V

    invoke-virtual {v0, v1}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v0

    filled-new-array {v0}, [Lfv1;

    move-result-object v0

    new-instance v1, LpV1;

    invoke-direct {v1, p5, p1, p2, p4}, LpV1;-><init>(Lkotlin/jvm/functions/Function2;JLxV1;)V

    const v2, -0x481c5327

    invoke-static {p3, v2, v1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v1

    const/16 v2, 0x30

    invoke-static {v0, v1, p3, v2}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_4
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_6

    new-instance v0, Lev1;

    const/4 v6, 0x2

    move v5, p0

    move-wide v1, p1

    move-object v3, p4

    move-object v4, p5

    invoke-direct/range {v0 .. v6}, Lev1;-><init>(JLjava/lang/Object;Lkotlin/jvm/functions/Function2;II)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static final d0(Ljava/lang/String;J)V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    invoke-static {p0, p1, p2}, Lb8;->s(Ljava/lang/String;J)V

    :cond_0
    return-void
.end method

.method public static final e(IILjava/util/List;)V
    .locals 1

    invoke-static {p0, p2}, Lgw2;->r(ILjava/util/List;)I

    move-result p0

    if-gez p0, :cond_0

    add-int/lit8 p0, p0, 0x1

    neg-int p0, p0

    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    if-ge p0, v0, :cond_1

    invoke-interface {p2, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkz0;

    iget v0, v0, Lkz0;->b:I

    if-ge v0, p1, :cond_1

    invoke-interface {p2, p0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkz0;

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static final e0(Lw2;)V
    .locals 2

    sget v0, LO80;->b:I

    iget v0, p0, Lw2;->b:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    iget v0, p0, Lw2;->c:I

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    const-string v0, "BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but "

    const-string v1, " was passed"

    invoke-static {v0, p0, v1}, LLz;->i(Ljava/lang/String;Lw2;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final f(LO31;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4

    invoke-virtual {p0, p1}, LO31;->f(Ljava/lang/Object;)I

    move-result v0

    if-gez v0, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    iget-object v2, p0, LO31;->c:[Ljava/lang/Object;

    aget-object v2, v2, v0

    :goto_1
    if-nez v2, :cond_2

    goto :goto_3

    :cond_2
    instance-of v3, v2, LP31;

    if-eqz v3, :cond_3

    move-object v3, v2

    check-cast v3, LP31;

    invoke-virtual {v3, p2}, LP31;->a(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_3
    if-eq v2, p2, :cond_4

    new-instance v3, LP31;

    invoke-direct {v3}, LP31;-><init>()V

    invoke-virtual {v3, v2}, LP31;->a(Ljava/lang/Object;)Z

    invoke-virtual {v3, p2}, LP31;->a(Ljava/lang/Object;)Z

    move-object p2, v3

    goto :goto_3

    :cond_4
    :goto_2
    move-object p2, v2

    :goto_3
    if-eqz v1, :cond_5

    not-int v0, v0

    iget-object v1, p0, LO31;->b:[Ljava/lang/Object;

    aput-object p1, v1, v0

    iget-object p0, p0, LO31;->c:[Ljava/lang/Object;

    aput-object p2, p0, v0

    return-void

    :cond_5
    iget-object p0, p0, LO31;->c:[Ljava/lang/Object;

    aput-object p2, p0, v0

    return-void
.end method

.method public static final f0(LL31;)V
    .locals 2

    sget-object p0, LT80;->d:LR80;

    const-string v0, "VISIBILITY"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p0, LMp2;->c:Lv10;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LMp2;

    iget-object v1, v1, LMp2;->a:Lw2;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static final g(ILjava/lang/StringBuilder;)V
    .locals 2

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p0, :cond_1

    const-string v1, "?"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, p0, -0x1

    if-ge v0, v1, :cond_0

    const-string v1, ","

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static final g0(LoM0;)I
    .locals 5

    iget-object v0, p0, LoM0;->k:Ljava/lang/Object;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    return v2

    :cond_0
    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    move v3, v2

    :goto_0
    if-ge v2, v1, :cond_1

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LpM0;

    iget v4, v4, LpM0;->m:I

    add-int/2addr v3, v4

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    div-int/2addr v3, v0

    iget p0, p0, LoM0;->q:I

    add-int/2addr v3, p0

    return v3
.end method

.method public static h(LvQ;)Lyt;
    .locals 2

    new-instance v0, Lm;

    const/16 v1, 0xc

    invoke-direct {v0, p0, v1}, Lm;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, LyB2;->v(Lwt;)Lyt;

    move-result-object p0

    return-object p0
.end method

.method public static final h0(Lh11;LVy0;)Lh11;
    .locals 1

    new-instance v0, LXy0;

    invoke-direct {v0, p1}, LXy0;-><init>(LVy0;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static i(Ljava/lang/Class;)Lnx;
    .locals 4

    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/Class;->isArray()Z

    move-result v1

    if-eqz v1, :cond_0

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p0}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object p0

    const-string v1, "getComponentType(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    move-result v1

    if-eqz v1, :cond_3

    sget-object v1, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance p0, Lnx;

    sget-object v1, LFZ1;->d:LSc0;

    invoke-virtual {v1}, LSc0;->g()LRc0;

    move-result-object v1

    new-instance v2, Lkx;

    invoke-virtual {v1}, LRc0;->b()LRc0;

    move-result-object v3

    iget-object v1, v1, LRc0;->a:LSc0;

    invoke-virtual {v1}, LSc0;->f()Lo41;

    move-result-object v1

    invoke-direct {v2, v3, v1}, Lkx;-><init>(LRc0;Lo41;)V

    invoke-direct {p0, v2, v0}, Lnx;-><init>(Lkx;I)V

    return-object p0

    :cond_1
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LnD0;->b(Ljava/lang/String;)LnD0;

    move-result-object p0

    invoke-virtual {p0}, LnD0;->d()LXr1;

    move-result-object p0

    const-string v1, "getPrimitiveType(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "topLevelFqName"

    if-lez v0, :cond_2

    new-instance v2, Lnx;

    iget-object p0, p0, LXr1;->d:Ljava/lang/Object;

    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LRc0;

    invoke-static {p0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lkx;

    invoke-virtual {p0}, LRc0;->b()LRc0;

    move-result-object v3

    iget-object p0, p0, LRc0;->a:LSc0;

    invoke-virtual {p0}, LSc0;->f()Lo41;

    move-result-object p0

    invoke-direct {v1, v3, p0}, Lkx;-><init>(LRc0;Lo41;)V

    add-int/lit8 v0, v0, -0x1

    invoke-direct {v2, v1, v0}, Lnx;-><init>(Lkx;I)V

    return-object v2

    :cond_2
    new-instance v2, Lnx;

    iget-object p0, p0, LXr1;->c:Ljava/lang/Object;

    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LRc0;

    invoke-static {p0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lkx;

    invoke-virtual {p0}, LRc0;->b()LRc0;

    move-result-object v3

    iget-object p0, p0, LRc0;->a:LSc0;

    invoke-virtual {p0}, LSc0;->f()Lo41;

    move-result-object p0

    invoke-direct {v1, v3, p0}, Lkx;-><init>(LRc0;Lo41;)V

    invoke-direct {v2, v1, v0}, Lnx;-><init>(Lkx;I)V

    return-object v2

    :cond_3
    invoke-static {p0}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object p0

    sget-object v1, LJA0;->a:Ljava/lang/String;

    invoke-virtual {p0}, Lkx;->a()LRc0;

    move-result-object v1

    const-string v2, "fqName"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, LJA0;->h:Ljava/util/HashMap;

    iget-object v1, v1, LRc0;->a:LSc0;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkx;

    if-nez v1, :cond_4

    goto :goto_1

    :cond_4
    move-object p0, v1

    :goto_1
    new-instance v1, Lnx;

    invoke-direct {v1, p0, v0}, Lnx;-><init>(Lkx;I)V

    return-object v1
.end method

.method public static final i0(Llk2;LtI0;)Llk2;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, LXg2;

    if-eqz v0, :cond_0

    check-cast p0, LXg2;

    invoke-interface {p0}, LXg2;->Y()Llk2;

    move-result-object p0

    invoke-static {p0, p1}, Lgw2;->i0(Llk2;LtI0;)Llk2;

    move-result-object p0

    return-object p0

    :cond_0
    if-eqz p1, :cond_4

    invoke-virtual {p1, p0}, LtI0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    instance-of v0, p0, LKU1;

    if-eqz v0, :cond_2

    new-instance v0, LOU1;

    check-cast p0, LKU1;

    invoke-direct {v0, p0, p1}, LOU1;-><init>(LKU1;LtI0;)V

    return-object v0

    :cond_2
    instance-of v0, p0, LW80;

    if-eqz v0, :cond_3

    new-instance v0, LZ80;

    check-cast p0, LW80;

    invoke-direct {v0, p0, p1}, LZ80;-><init>(LW80;LtI0;)V

    return-object v0

    :cond_3
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_4
    :goto_0
    return-object p0
.end method

.method public static final j(LfW1;Ljava/util/ArrayList;I)V
    .locals 3

    invoke-virtual {p0, p2}, LfW1;->l(I)Z

    move-result v0

    iget-object v1, p0, LfW1;->b:[I

    if-eqz v0, :cond_0

    invoke-virtual {p0, p2}, LfW1;->n(I)Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    add-int/lit8 v0, p2, 0x1

    mul-int/lit8 v2, p2, 0x5

    add-int/lit8 v2, v2, 0x3

    aget v2, v1, v2

    add-int/2addr v2, p2

    :goto_0
    if-ge v0, v2, :cond_1

    invoke-static {p0, p1, v0}, Lgw2;->j(LfW1;Ljava/util/ArrayList;I)V

    mul-int/lit8 p2, v0, 0x5

    add-int/lit8 p2, p2, 0x3

    aget p2, v1, p2

    add-int/2addr v0, p2

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static k()LO31;
    .locals 1

    sget-object v0, LXL1;->a:[J

    new-instance v0, LO31;

    invoke-direct {v0}, LO31;-><init>()V

    return-object v0
.end method

.method public static final n(Ldx;Ldx;)LJZ1;
    .locals 4

    const-string v0, "from"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "to"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Ldx;->i()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    invoke-interface {p1}, Ldx;->i()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    invoke-interface {p0}, Ldx;->i()Ljava/util/List;

    move-result-object p0

    const-string v0, "getDeclaredTypeParameters(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {p0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LEg2;

    invoke-interface {v3}, Lzx;->o()Lig2;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Ldx;->i()Ljava/util/List;

    move-result-object p0

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance p1, Ljava/util/ArrayList;

    invoke-static {p0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LEg2;

    invoke-interface {v0}, Lzx;->h()LKU1;

    move-result-object v0

    const-string v2, "getDefaultType(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LUv2;->l(LtI0;)LIZ1;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    invoke-static {v1, p1}, Ltz;->A1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object p0

    invoke-static {p0}, LfW0;->t0(Ljava/util/ArrayList;)Ljava/util/Map;

    move-result-object p0

    new-instance p1, LJZ1;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, LJZ1;-><init>(Ljava/lang/Object;I)V

    return-object p1
.end method

.method public static o(Ljava/io/File;)Z
    .locals 6

    invoke-virtual {p0}, Ljava/io/File;->isDirectory()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object p0

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    :cond_0
    array-length v2, p0

    move v3, v0

    move v4, v1

    :goto_0
    if-ge v3, v2, :cond_2

    aget-object v5, p0, v3

    invoke-static {v5}, Lgw2;->o(Ljava/io/File;)Z

    move-result v5

    if-eqz v5, :cond_1

    if-eqz v4, :cond_1

    move v4, v1

    goto :goto_1

    :cond_1
    move v4, v0

    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    return v4

    :cond_3
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    return v1
.end method

.method public static p(ILandroid/view/View;)Landroid/widget/EditText;
    .locals 4

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/ViewGroup;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-nez v0, :cond_1

    goto :goto_3

    :cond_1
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result p1

    if-lez p0, :cond_2

    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :cond_2
    add-int/lit8 p1, p1, -0x1

    :goto_1
    if-lez p0, :cond_3

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    goto :goto_2

    :cond_3
    const/4 v1, -0x1

    :goto_2
    if-eq p1, v1, :cond_5

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p0, v3}, Lgw2;->q(ILandroid/view/View;)Landroid/widget/EditText;

    move-result-object v3

    if-eqz v3, :cond_4

    return-object v3

    :cond_4
    add-int/2addr p1, p0

    goto :goto_2

    :cond_5
    instance-of p1, v0, LEG0;

    if-eqz p1, :cond_6

    :goto_3
    return-object v2

    :cond_6
    invoke-static {p0, v0}, Lgw2;->p(ILandroid/view/View;)Landroid/widget/EditText;

    move-result-object p0

    return-object p0
.end method

.method public static q(ILandroid/view/View;)Landroid/widget/EditText;
    .locals 4

    instance-of v0, p1, Landroid/widget/EditText;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/view/View;->isEnabled()Z

    move-result v0

    if-eqz v0, :cond_0

    check-cast p1, Landroid/widget/EditText;

    return-object p1

    :cond_0
    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_5

    instance-of v0, p1, LEG0;

    if-nez v0, :cond_5

    check-cast p1, Landroid/view/ViewGroup;

    const/4 v0, 0x0

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    if-lez p0, :cond_1

    invoke-static {v0, v1}, Lfk0;->w0(II)LBx0;

    move-result-object v0

    goto :goto_0

    :cond_1
    add-int/lit8 v1, v1, -0x1

    new-instance v2, Lzx0;

    const/4 v3, -0x1

    invoke-direct {v2, v1, v0, v3}, Lzx0;-><init>(III)V

    move-object v0, v2

    :goto_0
    iget v1, v0, Lzx0;->a:I

    iget v2, v0, Lzx0;->b:I

    iget v0, v0, Lzx0;->c:I

    if-lez v0, :cond_2

    if-le v1, v2, :cond_3

    :cond_2
    if-gez v0, :cond_5

    if-gt v2, v1, :cond_5

    :cond_3
    :goto_1
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p0, v3}, Lgw2;->q(ILandroid/view/View;)Landroid/widget/EditText;

    move-result-object v3

    if-eqz v3, :cond_4

    return-object v3

    :cond_4
    if-eq v1, v2, :cond_5

    add-int/2addr v1, v0

    goto :goto_1

    :cond_5
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final r(ILjava/util/List;)I
    .locals 4

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    const/4 v1, 0x0

    :goto_0
    if-gt v1, v0, :cond_2

    add-int v2, v1, v0

    ushr-int/lit8 v2, v2, 0x1

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkz0;

    iget v3, v3, Lkz0;->b:I

    invoke-static {v3, p0}, Lbz0;->u(II)I

    move-result v3

    if-gez v3, :cond_0

    add-int/lit8 v1, v2, 0x1

    goto :goto_0

    :cond_0
    if-lez v3, :cond_1

    add-int/lit8 v0, v2, -0x1

    goto :goto_0

    :cond_1
    return v2

    :cond_2
    add-int/lit8 v1, v1, 0x1

    neg-int p0, v1

    return p0
.end method

.method public static final s(JLjava/lang/String;Ljava/util/Locale;Ljava/util/LinkedHashMap;)Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "S:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p4, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-static {p3, p2}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p4, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    sget-object v0, Lht;->d:Ljava/time/ZoneId;

    invoke-static {p0, p1, p2, p3, p4}, LUv2;->A(JLjava/lang/String;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final t(Lw2;)V
    .locals 2

    sget v0, LK80;->b:I

    iget v0, p0, Lw2;->b:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    iget v0, p0, Lw2;->c:I

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    const-string v0, "BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but "

    const-string v1, " was passed"

    invoke-static {v0, p0, v1}, LLz;->i(Ljava/lang/String;Lw2;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final u(Landroid/view/View;Ljava/util/ArrayList;)V
    .locals 3

    instance-of v0, p0, Landroid/widget/EditText;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/view/View;->isEnabled()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "null cannot be cast to non-null type android.widget.EditText"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Landroid/widget/EditText;

    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_1

    instance-of v0, p0, LEG0;

    if-nez v0, :cond_1

    check-cast p0, Landroid/view/ViewGroup;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-static {v2, p1}, Lgw2;->u(Landroid/view/View;Ljava/util/ArrayList;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static final v(LHL0;IJLIk1;JLCn;LbJ0;ILp31;)LqX0;
    .locals 9

    move-object/from16 v0, p10

    sget-object v2, LFg1;->a:LFg1;

    invoke-virtual {p4, p1}, LIk1;->e(I)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v0, p1}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-eqz v2, :cond_0

    move-object v3, v2

    goto :goto_1

    :cond_0
    invoke-virtual/range {p0 .. p1}, LHL0;->a(I)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, v3}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v3, :cond_1

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LiX0;

    invoke-interface {v7, p2, p3}, LiX0;->P(J)Leo1;

    move-result-object v7

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p1, v4}, Lp31;->i(ILjava/lang/Object;)V

    move-object v3, v4

    :goto_1
    new-instance v0, LqX0;

    move v1, p1

    move-wide v4, p5

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move/from16 v2, p9

    invoke-direct/range {v0 .. v8}, LqX0;-><init>(IILjava/util/List;JLjava/lang/Object;LCn;LbJ0;)V

    return-object v0
.end method

.method public static w(LDc;)Landroid/content/Context;
    .locals 2

    iget-object p0, p0, LDc;->a:Ljava/util/ArrayList;

    const/4 v0, 0x0

    if-eqz p0, :cond_4

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LDc;

    instance-of v1, p0, LJt1;

    if-eqz v1, :cond_3

    check-cast p0, LJt1;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    iget-object v1, p0, LJt1;->i:Lcom/facebook/react/bridge/UIManager;

    if-eqz v1, :cond_0

    iget p0, p0, LJt1;->f:I

    invoke-interface {v1, p0}, Lcom/facebook/react/bridge/UIManager;->resolveView(I)Landroid/view/View;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_0

    :cond_0
    move-object p0, v0

    goto :goto_1

    :goto_0
    invoke-static {p0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p0

    :goto_1
    instance-of v1, p0, LiI1;

    if-eqz v1, :cond_1

    move-object p0, v0

    :cond_1
    check-cast p0, Landroid/view/View;

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    :cond_2
    return-object v0

    :cond_3
    invoke-static {p0}, Lgw2;->w(LDc;)Landroid/content/Context;

    move-result-object p0

    return-object p0

    :cond_4
    return-object v0
.end method

.method public static final x(LtI0;)LtI0;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, LXg2;

    if-eqz v0, :cond_0

    check-cast p0, LXg2;

    invoke-interface {p0}, LXg2;->G()LtI0;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final z(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Long;)Ljava/lang/Object;
    .locals 3

    instance-of v0, p0, LoB0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, LoB0;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_3

    iget-object v1, v0, LoB0;->b:Ljava/lang/Object;

    iget-object v0, v0, LoB0;->a:Ljava/lang/Object;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    return-object p0

    :cond_1
    invoke-static {v0, p1, p2}, Lgw2;->z(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Long;)Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_2

    invoke-static {v1, p1, p2}, Lgw2;->z(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Long;)Ljava/lang/Object;

    move-result-object p0

    :cond_2
    return-object p0

    :cond_3
    return-object v1
.end method


# virtual methods
.method public abstract A()Ljava/lang/String;
.end method

.method public abstract F()Ljava/lang/Class;
.end method

.method public abstract J()Z
.end method

.method public abstract T(Z)V
.end method

.method public U(Ljg0;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 9

    invoke-virtual {p1}, Ljg0;->A()V

    const-string v1, "shouldCancelWhenOutside"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v1

    iput-boolean v1, p1, Ljg0;->y:Z

    :cond_0
    const-string v1, "enabled"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v1

    iget-object v2, p1, Ljg0;->e:Landroid/view/View;

    if-eqz v2, :cond_1

    iget-boolean v2, p1, Ljg0;->i:Z

    if-eq v2, v1, :cond_1

    new-instance v2, Lhg0;

    const/4 v3, 0x0

    invoke-direct {v2, v3, p1}, Lhg0;-><init>(ILjg0;)V

    invoke-static {v2}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    :cond_1
    iput-boolean v1, p1, Ljg0;->i:Z

    :cond_2
    const-string v1, "hitSlop"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_c

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v2

    sget-object v3, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v2, v3, :cond_3

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    double-to-float v1, v1

    invoke-static {v1}, Lth0;->X(F)F

    move-result v1

    const/high16 v5, 0x7fc00000    # Float.NaN

    const/high16 v6, 0x7fc00000    # Float.NaN

    move v2, v1

    move v3, v1

    move v4, v1

    move-object v0, p1

    invoke-virtual/range {v0 .. v6}, Ljg0;->C(FFFFFF)V

    goto/16 :goto_5

    :cond_3
    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v1, "horizontal"

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    const/high16 v3, 0x7fc00000    # Float.NaN

    if-eqz v2, :cond_4

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    double-to-float v1, v1

    invoke-static {v1}, Lth0;->X(F)F

    move-result v1

    :goto_0
    move v2, v1

    goto :goto_1

    :cond_4
    move v1, v3

    goto :goto_0

    :goto_1
    const-string v4, "vertical"

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v4

    double-to-float v4, v4

    invoke-static {v4}, Lth0;->X(F)F

    move-result v4

    :goto_2
    move v5, v4

    goto :goto_3

    :cond_5
    move v4, v3

    goto :goto_2

    :goto_3
    const-string v6, "left"

    invoke-interface {v0, v6}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-interface {v0, v6}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v7

    double-to-float v1, v7

    invoke-static {v1}, Lth0;->X(F)F

    move-result v1

    :cond_6
    const-string v6, "top"

    invoke-interface {v0, v6}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-interface {v0, v6}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v7

    double-to-float v4, v7

    invoke-static {v4}, Lth0;->X(F)F

    move-result v4

    :cond_7
    const-string v6, "right"

    invoke-interface {v0, v6}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_8

    invoke-interface {v0, v6}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v7

    double-to-float v2, v7

    invoke-static {v2}, Lth0;->X(F)F

    move-result v2

    :cond_8
    const-string v6, "bottom"

    invoke-interface {v0, v6}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_9

    invoke-interface {v0, v6}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v5

    double-to-float v5, v5

    invoke-static {v5}, Lth0;->X(F)F

    move-result v5

    :cond_9
    const-string v6, "width"

    invoke-interface {v0, v6}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_a

    invoke-interface {v0, v6}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v7

    double-to-float v6, v7

    invoke-static {v6}, Lth0;->X(F)F

    move-result v6

    goto :goto_4

    :cond_a
    move v6, v3

    :goto_4
    const-string v7, "height"

    invoke-interface {v0, v7}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_b

    invoke-interface {v0, v7}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v7

    double-to-float v0, v7

    invoke-static {v0}, Lth0;->X(F)F

    move-result v3

    :cond_b
    move v0, v3

    move v3, v2

    move v2, v4

    move v4, v5

    move v5, v6

    move v6, v0

    move-object v0, p1

    invoke-virtual/range {v0 .. v6}, Ljg0;->C(FFFFFF)V

    :cond_c
    :goto_5
    const-string v1, "needsPointerData"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_d

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v1

    iput-boolean v1, p1, Ljg0;->p:Z

    :cond_d
    const-string v1, "manualActivation"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v1

    iput-boolean v1, p1, Ljg0;->u:Z

    :cond_e
    const-string v1, "mouseButton"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_f

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v1

    iput v1, p1, Ljg0;->D:I

    :cond_f
    return-void
.end method

.method public abstract V(Z)V
.end method

.method public abstract j0(Landroid/text/method/TransformationMethod;)Landroid/text/method/TransformationMethod;
.end method

.method public abstract l(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljg0;
.end method

.method public abstract m(Ljg0;)Lkg0;
.end method

.method public abstract y([Landroid/text/InputFilter;)[Landroid/text/InputFilter;
.end method
