.class public abstract LYd;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:[LqF0;

.field public static final b:Ly80;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFt1;

    const-class v1, LYd;

    const-string v2, "annotationsAttribute"

    const-string v3, "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;"

    const/4 v4, 0x1

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    new-array v2, v4, [LqF0;

    const/4 v3, 0x0

    aput-object v0, v2, v3

    sput-object v2, LYd;->a:[LqF0;

    sget-object v0, Ldg2;->b:LhJ1;

    const-class v2, LXd;

    invoke-virtual {v1, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Ly80;

    invoke-interface {v1}, LXD0;->h()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, LhJ1;->h(Ljava/lang/String;)I

    move-result v0

    const/16 v1, 0x9

    invoke-direct {v2, v0, v1}, Ly80;-><init>(II)V

    sput-object v2, LYd;->b:Ly80;

    return-void
.end method

.method public static final a(Ldg2;)LUd;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LYd;->a:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    sget-object v1, LYd;->b:Ly80;

    invoke-virtual {v1, p0, v0}, Ly80;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LXd;

    if-eqz p0, :cond_1

    iget-object p0, p0, LXd;->a:LUd;

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    return-object p0

    :cond_1
    :goto_0
    sget-object p0, LW81;->c:LTd;

    return-object p0
.end method
