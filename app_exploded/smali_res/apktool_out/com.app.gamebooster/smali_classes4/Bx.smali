.class public final LBx;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LCx;


# static fields
.field public static final b:LBx;

.field public static final c:LBx;

.field public static final d:LBx;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, LBx;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LBx;-><init>(I)V

    sput-object v0, LBx;->b:LBx;

    new-instance v0, LBx;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LBx;-><init>(I)V

    sput-object v0, LBx;->c:LBx;

    new-instance v0, LBx;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LBx;-><init>(I)V

    sput-object v0, LBx;->d:LBx;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LBx;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static b(Lzx;)Ljava/lang/String;
    .locals 2

    invoke-interface {p0}, LlM;->getName()Lo41;

    move-result-object v0

    const-string v1, "getName(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lpe0;->N(Lo41;)Ljava/lang/String;

    move-result-object v0

    instance-of v1, p0, LEg2;

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object p0

    const-string v1, "getContainingDeclaration(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v1, p0, Ldx;

    if-eqz v1, :cond_1

    check-cast p0, Lzx;

    invoke-static {p0}, LBx;->b(Lzx;)Ljava/lang/String;

    move-result-object p0

    goto :goto_0

    :cond_1
    instance-of v1, p0, LUj1;

    if-eqz v1, :cond_2

    check-cast p0, LUj1;

    check-cast p0, LVj1;

    iget-object p0, p0, LVj1;->f:LRc0;

    iget-object p0, p0, LRc0;->a:LSc0;

    const-string v1, "<this>"

    invoke-static {p0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LSc0;->e(LSc0;)Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Lpe0;->O(Ljava/util/List;)Ljava/lang/String;

    move-result-object p0

    goto :goto_0

    :cond_2
    const/4 p0, 0x0

    :goto_0
    if-eqz p0, :cond_3

    const-string v1, ""

    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x2e

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_3
    :goto_1
    return-object v0
.end method


# virtual methods
.method public final a(Lzx;LBR;)Ljava/lang/String;
    .locals 1

    iget v0, p0, LBx;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1}, LBx;->b(Lzx;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_0
    instance-of v0, p1, LEg2;

    if-eqz v0, :cond_0

    check-cast p1, LEg2;

    invoke-interface {p1}, LlM;->getName()Lo41;

    move-result-object p1

    const-string v0, "getName(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p2, p1, v0}, LBR;->O(Lo41;Z)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :cond_1
    invoke-interface {p1}, LlM;->getName()Lo41;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-interface {p1}, LlM;->f()LlM;

    move-result-object p1

    instance-of p2, p1, Ldx;

    if-nez p2, :cond_1

    invoke-static {v0}, Ltz;->H0(Ljava/util/List;)LHI1;

    move-result-object p1

    invoke-static {p1}, Lpe0;->O(Ljava/util/List;)Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1

    :pswitch_1
    instance-of v0, p1, LEg2;

    if-eqz v0, :cond_2

    check-cast p1, LEg2;

    invoke-interface {p1}, LlM;->getName()Lo41;

    move-result-object p1

    const-string v0, "getName(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p2, p1, v0}, LBR;->O(Lo41;Z)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_2
    invoke-static {p1}, LGR;->g(LlM;)LSc0;

    move-result-object p1

    const-string v0, "getFqName(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LSc0;->e(LSc0;)Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Lpe0;->O(Ljava/util/List;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_1
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
