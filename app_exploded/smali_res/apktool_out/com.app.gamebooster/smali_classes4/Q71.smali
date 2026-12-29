.class public final LQ71;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adjust/sdk/InstallReferrerReadListener;
.implements Lcom/adjust/sdk/OnThirdPartySharingSettingsReadListener;
.implements LLE;
.implements Lbr0;
.implements Lcr0;
.implements LpM;
.implements LE50;
.implements LE4;
.implements LW01;
.implements Lokhttp3/Callback;
.implements LCl2;
.implements Lfn2;
.implements LlI0;
.implements LwE1;
.implements LfB0;


# static fields
.field public static final b:LEf0;


# instance fields
.field public a:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LEf0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LEf0;-><init>(I)V

    sput-object v0, LQ71;->b:LEf0;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 4

    const/4 v0, 0x0

    sparse-switch p1, :sswitch_data_0

    .line 2
    new-instance p1, LuV0;

    .line 3
    :try_start_0
    const-string v1, "com.google.protobuf.DescriptorMessageInfoFactory"

    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 4
    const-string v2, "getInstance"

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v1, v3, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWZ0;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 5
    :catch_0
    sget-object v1, LQ71;->b:LEf0;

    :goto_0
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [LWZ0;

    sget-object v3, LEf0;->b:LEf0;

    aput-object v3, v2, v0

    const/4 v0, 0x1

    aput-object v1, v2, v0

    .line 7
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object v2, p1, LuV0;->a:[LWZ0;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    iput-object p1, p0, LQ71;->a:Ljava/lang/Object;

    return-void

    .line 11
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LQ71;->a:Ljava/lang/Object;

    return-void

    .line 13
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance p1, Ljava/util/Stack;

    invoke-direct {p1}, Ljava/util/Stack;-><init>()V

    iput-object p1, p0, LQ71;->a:Ljava/lang/Object;

    return-void

    .line 15
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    new-instance p1, LQz0;

    const/16 v0, 0x1d

    invoke-direct {p1, v0}, LQz0;-><init>(I)V

    iput-object p1, p0, LQ71;->a:Ljava/lang/Object;

    return-void

    .line 17
    :sswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LQ71;->a:Ljava/lang/Object;

    .line 19
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    return-void

    .line 20
    :sswitch_4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    new-instance p1, LT41;

    const/16 v0, 0x14

    invoke-direct {p1, v0}, LT41;-><init>(I)V

    iput-object p1, p0, LQ71;->a:Ljava/lang/Object;

    return-void

    .line 22
    :sswitch_5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, LQ71;->a:Ljava/lang/Object;

    return-void

    .line 24
    :sswitch_6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    sget-object p1, LGi2;->b:LGi2;

    .line 26
    invoke-static {p1}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object p1

    iput-object p1, p0, LQ71;->a:Ljava/lang/Object;

    return-void

    .line 27
    :sswitch_7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    new-instance p1, LPs;

    const/16 v0, 0x8

    invoke-direct {p1, v0}, LPs;-><init>(I)V

    iput-object p1, p0, LQ71;->a:Ljava/lang/Object;

    return-void

    .line 29
    :sswitch_8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object p1, p0, LQ71;->a:Ljava/lang/Object;

    return-void

    :sswitch_data_0
    .sparse-switch
        0x5 -> :sswitch_8
        0x6 -> :sswitch_7
        0xa -> :sswitch_6
        0xd -> :sswitch_5
        0x10 -> :sswitch_4
        0x12 -> :sswitch_3
        0x18 -> :sswitch_2
        0x1c -> :sswitch_1
        0x1d -> :sswitch_0
    .end sparse-switch
.end method

.method public constructor <init>(LZU0;LCl2;)V
    .locals 0

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LQ71;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ71;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static F(Lio0;)I
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    new-instance v0, Lcom/facebook/hermes/intl/JSRangeErrorException;

    invoke-virtual {p0}, Lio0;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v1, "Invalid DateStyle: "

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    return v1

    :cond_2
    const/4 p0, 0x0

    return p0
.end method

.method public static H(Lro0;)I
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    new-instance v0, Lcom/facebook/hermes/intl/JSRangeErrorException;

    invoke-virtual {p0}, Lro0;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v1, "Invalid DateStyle: "

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    return v1

    :cond_2
    const/4 p0, 0x0

    return p0
.end method

.method public static x(Ljava/lang/StringBuilder;[CC)V
    .locals 6

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    if-ge v1, v2, :cond_2

    array-length v2, p1

    move v3, v0

    :goto_1
    if-ge v3, v2, :cond_1

    aget-char v4, p1, v3

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->charAt(I)C

    move-result v5

    if-ne v5, v4, :cond_0

    invoke-virtual {p0, v1, p2}, Ljava/lang/StringBuilder;->setCharAt(IC)V

    goto :goto_2

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    :goto_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method


# virtual methods
.method public A(Lp2;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p2, Ljava/lang/StringBuilder;

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LBR;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, p2, v1}, LBR;->a0(LEg2;Ljava/lang/StringBuilder;Z)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public B(Lo41;Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LgD1;

    invoke-virtual {p1}, Lo41;->b()Ljava/lang/String;

    move-result-object p1

    const-string v1, "k"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    instance-of p1, p2, Ljava/lang/Integer;

    if-eqz p1, :cond_5

    check-cast p2, Ljava/lang/Integer;

    sget-object p1, LiI0;->b:Lbz2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, LiI0;->c:Ljava/util/LinkedHashMap;

    invoke-virtual {p1, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LiI0;

    if-nez p1, :cond_0

    sget-object p1, LiI0;->d:LiI0;

    :cond_0
    iput-object p1, v0, LgD1;->g:LiI0;

    return-void

    :cond_1
    const-string v1, "mv"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    instance-of p1, p2, [I

    if-eqz p1, :cond_5

    check-cast p2, [I

    iput-object p2, v0, LgD1;->a:[I

    return-void

    :cond_2
    const-string v1, "xs"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    instance-of p1, p2, Ljava/lang/String;

    if-eqz p1, :cond_5

    check-cast p2, Ljava/lang/String;

    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_5

    iput-object p2, v0, LgD1;->b:Ljava/lang/String;

    return-void

    :cond_3
    const-string v1, "xi"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    instance-of p1, p2, Ljava/lang/Integer;

    if-eqz p1, :cond_5

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, v0, LgD1;->c:I

    return-void

    :cond_4
    const-string v0, "pn"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    instance-of p1, p2, Ljava/lang/String;

    if-eqz p1, :cond_5

    check-cast p2, Ljava/lang/String;

    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    :cond_5
    return-void
.end method

.method public C(Landroidx/media3/common/Format;)I
    .locals 2

    iget-object v0, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-static {v0}, Landroidx/media3/common/MimeTypes;->isImage(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {p1}, Landroidx/media3/common/util/Util;->isBitmapFactorySupportedMimeType(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x4

    invoke-static {p1, v1, v1, v1}, LUG1;->c(IIII)I

    move-result p1

    return p1

    :cond_1
    const/4 p1, 0x1

    invoke-static {p1, v1, v1, v1}, LUG1;->c(IIII)I

    move-result p1

    return p1

    :cond_2
    :goto_0
    invoke-static {v1, v1, v1, v1}, LUG1;->c(IIII)I

    move-result p1

    return p1
.end method

.method public D(LIt1;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p2, Ljava/lang/StringBuilder;

    const-string v0, "setter"

    invoke-virtual {p0, p1, p2, v0}, LQ71;->M(Lut1;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public E(LBM0;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p2, Ljava/lang/StringBuilder;

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LBR;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p1, LBM0;->e:LRc0;

    const-string v2, "package"

    invoke-virtual {v0, v2}, LBR;->I(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, LRc0;->a:LSc0;

    const-string v2, "fqName"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LSc0;->e(LSc0;)Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Lpe0;->O(Ljava/util/List;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_0

    const-string v2, " "

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    iget-object v1, v0, LBR;->a:LER;

    invoke-virtual {v1}, LER;->n()Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, " in context of "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, LBM0;->d:Lt11;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, p2, v1}, LBR;->P(LlM;Ljava/lang/StringBuilder;Z)V

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public G(LTs;)LV01;
    .locals 1

    new-instance p1, LAl0;

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LT41;

    invoke-direct {p1, v0}, LAl0;-><init>(LT41;)V

    return-object p1
.end method

.method public I(FF)V
    .locals 1

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LHS;

    invoke-virtual {v0}, LHS;->B()Ltu;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Ltu;->f(FF)V

    return-void
.end method

.method public J(LBt1;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p2, Ljava/lang/StringBuilder;

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LBR;

    invoke-static {v0, p1, p2}, LBR;->n(LBR;Lzt1;Ljava/lang/StringBuilder;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public K(Lb02;)V
    .locals 5

    const-string v0, "newState"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Lg02;

    :cond_0
    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lb02;

    instance-of v3, v2, LdD1;

    if-eqz v3, :cond_1

    const/4 v3, 0x1

    goto :goto_0

    :cond_1
    sget-object v3, LGi2;->b:LGi2;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    :goto_0
    if-eqz v3, :cond_2

    goto :goto_1

    :cond_2
    instance-of v3, v2, LtJ;

    if-eqz v3, :cond_3

    iget v3, p1, Lb02;->a:I

    iget v4, v2, Lb02;->a:I

    if-le v3, v4, :cond_4

    :goto_1
    move-object v2, p1

    goto :goto_2

    :cond_3
    instance-of v3, v2, LV70;

    if-eqz v3, :cond_5

    :cond_4
    :goto_2
    invoke-virtual {v0, v1, v2}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_5
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public L(LWe0;Ljava/lang/StringBuilder;)V
    .locals 11

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LBR;

    iget-object v1, v0, LBR;->a:LER;

    iget-object v2, v0, LBR;->a:LER;

    invoke-virtual {v0}, LBR;->r()Z

    move-result v3

    const-string v4, "getTypeParameters(...)"

    const/4 v5, 0x1

    if-nez v3, :cond_c

    iget-object v3, v2, LER;->g:Lwp;

    sget-object v6, LER;->Y:[LqF0;

    const/4 v7, 0x5

    aget-object v7, v6, v7

    invoke-virtual {v3, v2, v7}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_b

    invoke-interface {p1}, Lkt;->f0()Ljava/util/List;

    move-result-object v3

    const-string v7, "getContextReceiverParameters(...)"

    invoke-static {v3, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v3, p2}, LBR;->C(Ljava/util/List;Ljava/lang/StringBuilder;)V

    const/4 v3, 0x0

    invoke-virtual {v0, p2, p1, v3}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    invoke-interface {p1}, LQY0;->getVisibility()LJR;

    move-result-object v3

    const-string v7, "getVisibility(...)"

    invoke-static {v3, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v3, p2}, LBR;->g0(LJR;Ljava/lang/StringBuilder;)Z

    invoke-virtual {v0, p1, p2}, LBR;->M(Lmt;Ljava/lang/StringBuilder;)V

    iget-object v3, v2, LER;->T:Lwp;

    const/16 v7, 0x2c

    aget-object v8, v6, v7

    invoke-virtual {v3, v2, v8}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v0, p1, p2}, LBR;->K(LQY0;Ljava/lang/StringBuilder;)V

    :cond_0
    invoke-virtual {v0, p1, p2}, LBR;->S(Lmt;Ljava/lang/StringBuilder;)V

    iget-object v3, v2, LER;->T:Lwp;

    aget-object v6, v6, v7

    invoke-virtual {v3, v2, v6}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    const-string v6, "suspend"

    if-eqz v3, :cond_9

    invoke-interface {p1}, LWe0;->isOperator()Z

    move-result v3

    const/16 v7, 0x27

    const/4 v8, 0x0

    const-string v9, "getOverriddenDescriptors(...)"

    if-eqz v3, :cond_4

    invoke-interface {p1}, Lmt;->g()Ljava/util/Collection;

    move-result-object v3

    invoke-static {v3, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/lang/Iterable;

    move-object v10, v3

    check-cast v10, Ljava/util/Collection;

    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LWe0;

    invoke-interface {v10}, LWe0;->isOperator()Z

    move-result v10

    if-eqz v10, :cond_2

    iget-object v3, v2, LER;->O:Lwp;

    sget-object v10, LER;->Y:[LqF0;

    aget-object v10, v10, v7

    invoke-virtual {v3, v2, v10}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_4

    :cond_3
    :goto_0
    move v3, v5

    goto :goto_1

    :cond_4
    move v3, v8

    :goto_1
    invoke-interface {p1}, LWe0;->isInfix()Z

    move-result v10

    if-eqz v10, :cond_8

    invoke-interface {p1}, Lmt;->g()Ljava/util/Collection;

    move-result-object v10

    invoke-static {v10, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v10, Ljava/lang/Iterable;

    move-object v9, v10

    check-cast v9, Ljava/util/Collection;

    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_5

    goto :goto_2

    :cond_5
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_6
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_7

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LWe0;

    invoke-interface {v10}, LWe0;->isInfix()Z

    move-result v10

    if-eqz v10, :cond_6

    iget-object v9, v2, LER;->O:Lwp;

    sget-object v10, LER;->Y:[LqF0;

    aget-object v7, v10, v7

    invoke-virtual {v9, v2, v7}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_8

    :cond_7
    :goto_2
    move v8, v5

    :cond_8
    invoke-interface {p1}, LWe0;->u()Z

    move-result v2

    const-string v7, "tailrec"

    invoke-virtual {v0, p2, v2, v7}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    invoke-interface {p1}, LWe0;->isSuspend()Z

    move-result v2

    invoke-virtual {v0, p2, v2, v6}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    invoke-interface {p1}, LWe0;->isInline()Z

    move-result v2

    const-string v6, "inline"

    invoke-virtual {v0, p2, v2, v6}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    const-string v2, "infix"

    invoke-virtual {v0, p2, v8, v2}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    const-string v2, "operator"

    invoke-virtual {v0, p2, v3, v2}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    goto :goto_3

    :cond_9
    invoke-interface {p1}, LWe0;->isSuspend()Z

    move-result v2

    invoke-virtual {v0, p2, v2, v6}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    :goto_3
    invoke-virtual {v0, p1, p2}, LBR;->J(Lmt;Ljava/lang/StringBuilder;)V

    invoke-virtual {v0}, LBR;->u()Z

    move-result v2

    if-eqz v2, :cond_b

    invoke-interface {p1}, LWe0;->i0()Z

    move-result v2

    if-eqz v2, :cond_a

    const-string v2, "/*isHiddenToOvercomeSignatureClash*/ "

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_a
    invoke-interface {p1}, LWe0;->k0()Z

    move-result v2

    if-eqz v2, :cond_b

    const-string v2, "/*isHiddenForResolutionEverywhereBesideSupercalls*/ "

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_b
    const-string v2, "fun"

    invoke-virtual {v0, v2}, LBR;->I(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " "

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Lkt;->getTypeParameters()Ljava/util/List;

    move-result-object v2

    invoke-static {v2, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v2, p2, v5}, LBR;->c0(Ljava/util/List;Ljava/lang/StringBuilder;Z)V

    invoke-virtual {v0, p1, p2}, LBR;->U(Lmt;Ljava/lang/StringBuilder;)V

    :cond_c
    invoke-virtual {v0, p1, p2, v5}, LBR;->P(LlM;Ljava/lang/StringBuilder;Z)V

    invoke-interface {p1}, Lkt;->z()Ljava/util/List;

    move-result-object v2

    const-string v3, "getValueParameters(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/util/Collection;

    invoke-interface {p1}, Lkt;->X()Z

    move-result v3

    invoke-virtual {v0, v2, v3, p2}, LBR;->f0(Ljava/util/Collection;ZLjava/lang/StringBuilder;)V

    invoke-virtual {v0, p1, p2}, LBR;->V(Lmt;Ljava/lang/StringBuilder;)V

    invoke-interface {p1}, Lkt;->getReturnType()LtI0;

    move-result-object v2

    iget-object v3, v1, LER;->l:Lwp;

    sget-object v5, LER;->Y:[LqF0;

    const/16 v6, 0xa

    aget-object v6, v5, v6

    invoke-virtual {v3, v1, v6}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_f

    iget-object v3, v1, LER;->k:Lwp;

    const/16 v6, 0x9

    aget-object v5, v5, v6

    invoke-virtual {v3, v1, v5}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_d

    if-eqz v2, :cond_d

    sget-object v1, LhI0;->e:Lo41;

    sget-object v1, LFZ1;->d:LSc0;

    invoke-static {v2, v1}, LhI0;->E(LtI0;LSc0;)Z

    move-result v1

    if-nez v1, :cond_f

    :cond_d
    const-string v1, ": "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-nez v2, :cond_e

    const-string v1, "[NULL]"

    goto :goto_4

    :cond_e
    invoke-virtual {v0, v2}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object v1

    :goto_4
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_f
    invoke-interface {p1}, Lkt;->getTypeParameters()Ljava/util/List;

    move-result-object p1

    invoke-static {p1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, p1, p2}, LBR;->h0(Ljava/util/List;Ljava/lang/StringBuilder;)V

    return-void
.end method

.method public M(Lut1;Ljava/lang/StringBuilder;Ljava/lang/String;)V
    .locals 5

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LBR;

    iget-object v1, v0, LBR;->a:LER;

    iget-object v2, v1, LER;->H:Lwp;

    sget-object v3, LER;->Y:[LqF0;

    const/16 v4, 0x20

    aget-object v3, v3, v4

    invoke-virtual {v2, v1, v3}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lvt1;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_2

    const/4 p3, 0x1

    if-eq v1, p3, :cond_1

    const/4 p1, 0x2

    if-ne v1, p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    invoke-virtual {p0, p1, p2}, LQ71;->L(LWe0;Ljava/lang/StringBuilder;)V

    return-void

    :cond_2
    invoke-virtual {v0, p1, p2}, LBR;->K(LQY0;Ljava/lang/StringBuilder;)V

    const-string v1, " for "

    invoke-virtual {p3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lut1;->H0()Lzt1;

    move-result-object p1

    const-string p3, "getCorrespondingProperty(...)"

    invoke-static {p1, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, p1, p2}, LBR;->n(LBR;Lzt1;Ljava/lang/StringBuilder;)V

    return-void
.end method

.method public N(LYw;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    iget-boolean v0, p1, LYw;->E:Z

    check-cast p2, Ljava/lang/StringBuilder;

    iget-object v1, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v1, LBR;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x0

    invoke-virtual {v1, p2, p1, v2}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    iget-object v2, v1, LBR;->a:LER;

    iget-object v3, v2, LER;->o:Lwp;

    sget-object v4, LER;->Y:[LqF0;

    const/16 v5, 0xd

    aget-object v5, v4, v5

    invoke-virtual {v3, v2, v5}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-nez v3, :cond_0

    invoke-virtual {p1}, LYw;->U()Ldx;

    move-result-object v3

    invoke-interface {v3}, Ldx;->k()LN01;

    move-result-object v3

    sget-object v7, LN01;->c:LN01;

    if-eq v3, v7, :cond_1

    :cond_0
    invoke-virtual {p1}, LYe0;->getVisibility()LJR;

    move-result-object v3

    const-string v7, "getVisibility(...)"

    invoke-static {v3, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v3, p2}, LBR;->g0(LJR;Ljava/lang/StringBuilder;)Z

    move-result v3

    if-eqz v3, :cond_1

    move v3, v6

    goto :goto_0

    :cond_1
    move v3, v5

    :goto_0
    invoke-virtual {v1, p1, p2}, LBR;->J(Lmt;Ljava/lang/StringBuilder;)V

    iget-object v7, v2, LER;->P:Lwp;

    const/16 v8, 0x28

    aget-object v8, v4, v8

    invoke-virtual {v7, v2, v8}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Boolean;

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    if-nez v7, :cond_3

    if-eqz v0, :cond_3

    if-eqz v3, :cond_2

    goto :goto_1

    :cond_2
    move v3, v5

    goto :goto_2

    :cond_3
    :goto_1
    move v3, v6

    :goto_2
    if-eqz v3, :cond_4

    const-string v7, "constructor"

    invoke-virtual {v1, v7}, LBR;->I(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4
    invoke-virtual {p1}, LYw;->T0()Ldx;

    move-result-object v7

    const-string v8, "getContainingDeclaration(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v8, v2, LER;->A:Lwp;

    const/16 v9, 0x19

    aget-object v10, v4, v9

    invoke-virtual {v8, v2, v10}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    if-eqz v8, :cond_6

    if-eqz v3, :cond_5

    const-string v3, " "

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_5
    invoke-virtual {v1, v7, p2, v6}, LBR;->P(LlM;Ljava/lang/StringBuilder;Z)V

    invoke-virtual {p1}, LYe0;->getTypeParameters()Ljava/util/List;

    move-result-object v3

    invoke-virtual {v1, v3, p2, v5}, LBR;->c0(Ljava/util/List;Ljava/lang/StringBuilder;Z)V

    :cond_6
    invoke-virtual {p1}, LYe0;->z()Ljava/util/List;

    move-result-object v3

    const-string v5, "getValueParameters(...)"

    invoke-static {v3, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/util/Collection;

    invoke-interface {p1}, Lkt;->X()Z

    move-result v6

    invoke-virtual {v1, v3, v6, p2}, LBR;->f0(Ljava/util/Collection;ZLjava/lang/StringBuilder;)V

    iget-object v3, v2, LER;->q:Lwp;

    const/16 v6, 0xf

    aget-object v4, v4, v6

    invoke-virtual {v3, v2, v4}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_9

    if-nez v0, :cond_9

    invoke-interface {v7}, Ldx;->v()LYw;

    move-result-object v0

    if-eqz v0, :cond_9

    check-cast v0, LYe0;

    invoke-virtual {v0}, LYe0;->z()Ljava/util/List;

    move-result-object v0

    invoke-static {v0, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_7
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LMl2;

    invoke-virtual {v5}, LMl2;->I0()Z

    move-result v6

    if-nez v6, :cond_7

    iget-object v5, v5, LMl2;->k:LtI0;

    if-nez v5, :cond_7

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_8
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_9

    const-string v0, " : "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "this"

    invoke-virtual {v1, v0}, LBR;->I(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v7, LHd;->B:LHd;

    const/16 v8, 0x18

    const-string v4, ", "

    const-string v5, "("

    const-string v6, ")"

    invoke-static/range {v3 .. v8}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_9
    iget-object v0, v2, LER;->A:Lwp;

    sget-object v3, LER;->Y:[LqF0;

    aget-object v3, v3, v9

    invoke-virtual {v0, v2, v3}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual {p1}, LYe0;->getTypeParameters()Ljava/util/List;

    move-result-object p1

    invoke-virtual {v1, p1, p2}, LBR;->h0(Ljava/util/List;Ljava/lang/StringBuilder;)V

    :cond_a
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public O(ILjava/lang/Object;LoM1;)V
    .locals 2

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Ljz;

    check-cast p2, LZZ0;

    const/4 v1, 0x3

    invoke-virtual {v0, p1, v1}, Ljz;->j1(II)V

    iget-object v1, v0, Ljz;->i:LQ71;

    invoke-interface {p3, p2, v1}, LoM1;->e(Ljava/lang/Object;LQ71;)V

    const/4 p2, 0x4

    invoke-virtual {v0, p1, p2}, Ljz;->j1(II)V

    return-void
.end method

.method public a()V
    .locals 0

    return-void
.end method

.method public b()V
    .locals 8

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LeY0;

    iget-object v1, v0, LeY0;->R0:Landroid/view/Surface;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v0, LeY0;->G0:LhJ1;

    iget-object v4, v0, LeY0;->R0:Landroid/view/Surface;

    iget-object v1, v3, LhJ1;->a:Ljava/lang/Object;

    check-cast v1, Landroid/os/Handler;

    if-eqz v1, :cond_0

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v5

    new-instance v2, Lcn2;

    const/4 v7, 0x0

    invoke-direct/range {v2 .. v7}, Lcn2;-><init>(Ljava/lang/Object;Ljava/lang/Object;JI)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    const/4 v1, 0x1

    iput-boolean v1, v0, LeY0;->U0:Z

    return-void
.end method

.method public c(LF00;I)V
    .locals 13

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LDH1;

    iget-object v1, v0, LKQ;->b:Ljm;

    const/4 v2, 0x0

    if-eqz p1, :cond_3

    iget-object v3, v0, LDH1;->d:LPr0;

    invoke-virtual {p1}, LF00;->H()V

    iget-object v4, p1, LF00;->b:Ler0;

    iget-boolean v5, v0, LDH1;->c:Z

    invoke-interface {v3, v4, v5}, LPr0;->createImageTranscoder(Ler0;Z)LOr0;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, v0, LDH1;->e:Lvs1;

    move-object v4, v3

    check-cast v4, LDm;

    iget-object v5, v4, LDm;->c:Lys1;

    const-string v12, "ResizeAndRotateProducer"

    invoke-interface {v5, v3, v12}, Lys1;->k(Lvs1;Ljava/lang/String;)V

    iget-object v4, v4, LDm;->a:LIr0;

    iget-object v5, v0, LDH1;->h:LEH1;

    iget-object v5, v5, LEH1;->b:LHw0;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v8, LkZ0;

    iget-object v5, v5, LHw0;->b:Ljava/lang/Object;

    check-cast v5, LhZ0;

    iget-object v7, v5, LhZ0;->j:[I

    const/4 v9, 0x0

    aget v7, v7, v9

    invoke-direct {v8, v5, v7}, LkZ0;-><init>(LhZ0;I)V

    :try_start_0
    iget-object v9, v4, LIr0;->i:LLJ1;

    iget-object v10, v4, LIr0;->h:LFH1;

    invoke-virtual {p1}, LF00;->H()V

    iget-object v11, p1, LF00;->j:Landroid/graphics/ColorSpace;

    move-object v7, p1

    invoke-interface/range {v6 .. v11}, LOr0;->c(LF00;LkZ0;LLJ1;LFH1;Landroid/graphics/ColorSpace;)Ly80;

    move-result-object p1

    iget v5, p1, Ly80;->b:I

    const/4 v9, 0x2

    if-eq v5, v9, :cond_1

    iget-object v4, v4, LIr0;->h:LFH1;

    invoke-interface {v6}, LOr0;->a()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v7, v4, p1, v6}, LDH1;->m(LF00;LFH1;Ly80;Ljava/lang/String;)Lss0;

    move-result-object v2

    invoke-virtual {v8}, LkZ0;->e()LjZ0;

    move-result-object p1

    invoke-static {p1}, LAN;->D(Ljava/io/Closeable;)LAN;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v4, LF00;

    invoke-direct {v4, p1}, LF00;-><init>(LAN;)V

    sget-object v0, LDO;->a:Ler0;

    iput-object v0, v4, LF00;->b:Ler0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {v4}, LF00;->A()V

    move-object v0, v3

    check-cast v0, LDm;

    iget-object v0, v0, LDm;->c:Lys1;

    invoke-interface {v0, v3, v12, v2}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    const/4 v0, 0x1

    if-eq v5, v0, :cond_0

    or-int/lit8 p2, p2, 0x10

    :cond_0
    invoke-virtual {v1, p2, v4}, Ljm;->g(ILjava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    invoke-virtual {v4}, LF00;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {p1}, LAN;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    invoke-virtual {v8}, LkZ0;->close()V

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_2

    :catch_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :catchall_1
    move-exception v0

    goto :goto_0

    :catchall_2
    move-exception v0

    :try_start_5
    invoke-virtual {v4}, LF00;->close()V

    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :goto_0
    :try_start_6
    invoke-static {p1}, LAN;->h(LAN;)V

    throw v0

    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    const-string v0, "Error while transcoding the image"

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :goto_1
    :try_start_7
    move-object v0, v3

    check-cast v0, LDm;

    iget-object v0, v0, LDm;->c:Lys1;

    invoke-interface {v0, v3, v12, p1, v2}, Lys1;->h(Lvs1;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V

    invoke-static {p2}, Ljm;->a(I)Z

    move-result p2

    if-eqz p2, :cond_2

    invoke-virtual {v1, p1}, Ljm;->e(Ljava/lang/Throwable;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    :cond_2
    invoke-virtual {v8}, LkZ0;->close()V

    return-void

    :goto_2
    invoke-virtual {v8}, LkZ0;->close()V

    throw p1

    :cond_3
    invoke-virtual {v1, p2, v2}, Ljm;->g(ILjava/lang/Object;)V

    return-void
.end method

.method public create()Ljava/lang/Object;
    .locals 9

    new-instance v0, LW00;

    iget-object v1, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v1, LOk;

    iget-object v2, v1, LOk;->a:Ljava/lang/Object;

    check-cast v2, Lzh0;

    iget-object v3, v1, LOk;->b:Ljava/lang/Object;

    check-cast v3, Lzh0;

    iget-object v4, v1, LOk;->c:Ljava/lang/Object;

    check-cast v4, Lzh0;

    iget-object v5, v1, LOk;->d:Ljava/lang/Object;

    check-cast v5, Lzh0;

    iget-object v6, v1, LOk;->e:Ljava/lang/Object;

    check-cast v6, LS00;

    iget-object v7, v1, LOk;->f:Ljava/lang/Object;

    check-cast v7, LS00;

    iget-object v1, v1, LOk;->g:Ljava/lang/Object;

    check-cast v1, LjU;

    move-object v8, v7

    move-object v7, v1

    move-object v1, v2

    move-object v2, v3

    move-object v3, v4

    move-object v4, v5

    move-object v5, v6

    move-object v6, v8

    invoke-direct/range {v0 .. v7}, LW00;-><init>(Lzh0;Lzh0;Lzh0;Lzh0;LS00;LS00;LjU;)V

    return-object v0
.end method

.method public d(LF00;ILMv1;Lar0;)LVy;
    .locals 6

    invoke-virtual {p1}, LF00;->H()V

    iget-object v0, p1, LF00;->b:Ler0;

    iget-object v1, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v1, LyQ;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LF00;->H()V

    iget-object v3, p1, LF00;->j:Landroid/graphics/ColorSpace;

    goto :goto_0

    :cond_0
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v3, v4

    :goto_0
    sget-object v5, LDO;->a:Ler0;

    if-ne v0, v5, :cond_2

    iget-object v0, v1, LyQ;->e:Ljava/lang/Object;

    check-cast v0, Lno1;

    iget-object p4, p4, Lar0;->a:Landroid/graphics/Bitmap$Config;

    invoke-interface {v0, p1, p4, p2, v3}, Lno1;->i(LF00;Landroid/graphics/Bitmap$Config;ILandroid/graphics/ColorSpace;)LAN;

    move-result-object p2

    :try_start_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LF00;->H()V

    iget p4, p1, LF00;->c:I

    invoke-virtual {p1}, LF00;->H()V

    iget p1, p1, LF00;->d:I

    sget v0, LBN;->i:I

    new-instance v0, LBN;

    invoke-direct {v0, p2, p3, p4, p1}, LBN;-><init>(LAN;LMv1;II)V

    const-string p1, "is_rounded"

    sget-object p3, Lim;->c:Ljava/util/HashSet;

    invoke-virtual {p3, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_1

    iget-object p3, v0, Lim;->a:Ljava/util/HashMap;

    invoke-virtual {p3, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    invoke-virtual {p2}, LAN;->close()V

    return-object v0

    :catchall_0
    move-exception p1

    invoke-static {p2}, LAN;->h(LAN;)V

    throw p1

    :cond_2
    sget-object v2, LDO;->c:Ler0;

    if-ne v0, v2, :cond_5

    invoke-virtual {p1}, LF00;->H()V

    iget v0, p1, LF00;->e:I

    const/4 v2, -0x1

    if-eq v0, v2, :cond_4

    invoke-virtual {p1}, LF00;->H()V

    iget v0, p1, LF00;->f:I

    if-eq v0, v2, :cond_4

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v1, LyQ;->b:Ljava/lang/Object;

    check-cast v0, Lcr0;

    if-eqz v0, :cond_3

    invoke-interface {v0, p1, p2, p3, p4}, Lcr0;->d(LF00;ILMv1;Lar0;)LVy;

    move-result-object p1

    return-object p1

    :cond_3
    invoke-virtual {v1, p1, p4}, LyQ;->c(LF00;Lar0;)LBN;

    move-result-object p1

    return-object p1

    :cond_4
    new-instance p2, Lcom/facebook/imagepipeline/decoder/DecodeException;

    const-string p3, "image width or height is incorrect"

    invoke-direct {p2, p3, p1}, Lcom/facebook/imagepipeline/decoder/DecodeException;-><init>(Ljava/lang/String;LF00;)V

    throw p2

    :cond_5
    sget-object v2, LDO;->j:Ler0;

    if-ne v0, v2, :cond_7

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v1, LyQ;->c:Ljava/lang/Object;

    check-cast v0, Lcr0;

    if-eqz v0, :cond_6

    invoke-interface {v0, p1, p2, p3, p4}, Lcr0;->d(LF00;ILMv1;Lar0;)LVy;

    move-result-object p1

    return-object p1

    :cond_6
    invoke-virtual {v1, p1, p4}, LyQ;->c(LF00;Lar0;)LBN;

    move-result-object p1

    return-object p1

    :cond_7
    sget-object v2, LDO;->m:Ler0;

    if-ne v0, v2, :cond_9

    iget-object v0, v1, LyQ;->d:Ljava/lang/Object;

    check-cast v0, Lcr0;

    if-eqz v0, :cond_8

    invoke-interface {v0, p1, p2, p3, p4}, Lcr0;->d(LF00;ILMv1;Lar0;)LVy;

    move-result-object p1

    return-object p1

    :cond_8
    return-object v4

    :cond_9
    sget-object p2, Ler0;->c:Ler0;

    if-eq v0, p2, :cond_a

    invoke-virtual {v1, p1, p4}, LyQ;->c(LF00;Lar0;)LBN;

    move-result-object p1

    return-object p1

    :cond_a
    new-instance p2, Lcom/facebook/imagepipeline/decoder/DecodeException;

    const-string p3, "unknown image format"

    invoke-direct {p2, p3, p1}, Lcom/facebook/imagepipeline/decoder/DecodeException;-><init>(Ljava/lang/String;LF00;)V

    throw p2
.end method

.method public e(LCt1;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p2, Ljava/lang/StringBuilder;

    const-string v0, "getter"

    invoke-virtual {p0, p1, p2, v0}, LQ71;->M(Lut1;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public f(LMl2;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p2, Ljava/lang/StringBuilder;

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LBR;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1, p2, v1}, LBR;->e0(LMl2;ZLjava/lang/StringBuilder;Z)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public g(Ljava/lang/Object;)I
    .locals 1

    check-cast p1, LaH;

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LCl2;

    iget-object p1, p1, LaH;->b:LAN;

    invoke-virtual {p1}, LAN;->p()Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, LCl2;->g(Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public h(LhK0;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p2, Ljava/lang/StringBuilder;

    invoke-virtual {p1}, LmM;->getName()Lo41;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public i(Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;)V
    .locals 4

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LeY0;

    iget-object v1, p1, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;->a:Landroidx/media3/common/Format;

    const/16 v2, 0x1b59

    const/4 v3, 0x0

    invoke-virtual {v0, p1, v1, v3, v2}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    iput-object p1, v0, LUX0;->y0:Landroidx/media3/exoplayer/ExoPlaybackException;

    return-void
.end method

.method public j()V
    .locals 3

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LeY0;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, LeY0;->G0(II)V

    return-void
.end method

.method public k(Lvs;)V
    .locals 5

    invoke-virtual {p1}, Lvs;->k()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {p1}, Lvs;->size()I

    move-result v0

    sget-object v1, LIJ1;->h:[I

    invoke-static {v1, v0}, Ljava/util/Arrays;->binarySearch([II)I

    move-result v0

    if-gez v0, :cond_0

    add-int/lit8 v0, v0, 0x1

    neg-int v0, v0

    add-int/lit8 v0, v0, -0x1

    :cond_0
    add-int/lit8 v2, v0, 0x1

    aget v2, v1, v2

    iget-object v3, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v3, Ljava/util/Stack;

    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_5

    invoke-virtual {v3}, Ljava/util/Stack;->peek()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lvs;

    invoke-virtual {v4}, Lvs;->size()I

    move-result v4

    if-lt v4, v2, :cond_1

    goto :goto_2

    :cond_1
    aget v0, v1, v0

    invoke-virtual {v3}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lvs;

    :goto_0
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {v3}, Ljava/util/Stack;->peek()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lvs;

    invoke-virtual {v2}, Lvs;->size()I

    move-result v2

    if-ge v2, v0, :cond_2

    invoke-virtual {v3}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lvs;

    new-instance v4, LIJ1;

    invoke-direct {v4, v2, v1}, LIJ1;-><init>(Lvs;Lvs;)V

    move-object v1, v4

    goto :goto_0

    :cond_2
    new-instance v0, LIJ1;

    invoke-direct {v0, v1, p1}, LIJ1;-><init>(Lvs;Lvs;)V

    :goto_1
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_4

    sget-object p1, LIJ1;->h:[I

    iget v1, v0, LIJ1;->b:I

    invoke-static {p1, v1}, Ljava/util/Arrays;->binarySearch([II)I

    move-result v1

    if-gez v1, :cond_3

    add-int/lit8 v1, v1, 0x1

    neg-int v1, v1

    add-int/lit8 v1, v1, -0x1

    :cond_3
    add-int/lit8 v1, v1, 0x1

    aget p1, p1, v1

    invoke-virtual {v3}, Ljava/util/Stack;->peek()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lvs;

    invoke-virtual {v1}, Lvs;->size()I

    move-result v1

    if-ge v1, p1, :cond_4

    invoke-virtual {v3}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lvs;

    new-instance v1, LIJ1;

    invoke-direct {v1, p1, v0}, LIJ1;-><init>(Lvs;Lvs;)V

    move-object v0, v1

    goto :goto_1

    :cond_4
    invoke-virtual {v3, v0}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_5
    :goto_2
    invoke-virtual {v3, p1}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_6
    instance-of v0, p1, LIJ1;

    if-eqz v0, :cond_7

    check-cast p1, LIJ1;

    iget-object v0, p1, LIJ1;->c:Lvs;

    invoke-virtual {p0, v0}, LQ71;->k(Lvs;)V

    iget-object p1, p1, LIJ1;->d:Lvs;

    invoke-virtual {p0, p1}, LQ71;->k(Lvs;)V

    return-void

    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    add-int/lit8 v2, v2, 0x31

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "Has a new type of ByteString been created? Found "

    invoke-static {v2, p1, v1}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public l(LlS;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p2, Ljava/lang/StringBuilder;

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LBR;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-virtual {v0, p2, p1, v1}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    iget-object v1, p1, LlS;->g:LJR;

    const-string v2, "getVisibility(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1, p2}, LBR;->g0(LJR;Ljava/lang/StringBuilder;)Z

    invoke-virtual {v0, p1, p2}, LBR;->K(LQY0;Ljava/lang/StringBuilder;)V

    const-string v1, "typealias"

    invoke-virtual {v0, v1}, LBR;->I(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, p2, v1}, LBR;->P(LlM;Ljava/lang/StringBuilder;Z)V

    invoke-virtual {p1}, LlS;->i()Ljava/util/List;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p2, v2}, LBR;->c0(Ljava/util/List;Ljava/lang/StringBuilder;Z)V

    invoke-virtual {v0, p1, p2}, LBR;->A(LAx;Ljava/lang/StringBuilder;)V

    const-string v1, " = "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, LlS;->J0()LKU1;

    move-result-object p1

    invoke-virtual {v0, p1}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public m(Lo41;Lnx;)V
    .locals 0

    return-void
.end method

.method public n(Lt11;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p2, Ljava/lang/StringBuilder;

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LBR;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, p2, v1}, LBR;->P(LlM;Ljava/lang/StringBuilder;Z)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public o(Lo41;)LmI0;
    .locals 1

    invoke-virtual {p1}, Lo41;->b()Ljava/lang/String;

    move-result-object p1

    const-string v0, "d1"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance p1, LeD1;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LeD1;-><init>(LlI0;I)V

    return-object p1

    :cond_0
    const-string v0, "d2"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, LeD1;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, LeD1;-><init>(LlI0;I)V

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public onActivityResult(Ljava/lang/Object;)V
    .locals 6

    check-cast p1, Ljava/util/Map;

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/String;

    invoke-interface {v1, v3}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object p1

    invoke-direct {v3, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result p1

    new-array p1, p1, [I

    move v4, v2

    :goto_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-ge v4, v5, :cond_1

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-eqz v5, :cond_0

    move v5, v2

    goto :goto_1

    :cond_0
    const/4 v5, -0x1

    :goto_1
    aput v5, p1, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    iget-object v2, v0, Landroidx/fragment/app/x;->F:Ljava/util/ArrayDeque;

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljd0;

    const-string v3, "FragmentManager"

    if-nez v2, :cond_2

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "No permissions were requested for "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_2
    iget-object v4, v2, Ljd0;->a:Ljava/lang/String;

    iget v2, v2, Ljd0;->b:I

    iget-object v0, v0, Landroidx/fragment/app/x;->c:Landroidx/fragment/app/B;

    invoke-virtual {v0, v4}, Landroidx/fragment/app/B;->c(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object v0

    if-nez v0, :cond_3

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Permission request result delivered for unknown Fragment "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_3
    invoke-virtual {v0, v2, v1, p1}, Landroidx/fragment/app/o;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    return-void
.end method

.method public onFail(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/ActivityHandler;

    invoke-static {v0}, Lcom/adjust/sdk/ActivityHandler;->e0(Lcom/adjust/sdk/ActivityHandler;)Lcom/adjust/sdk/ILogger;

    move-result-object v0

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {v0, p1, v1}, Lcom/adjust/sdk/ILogger;->debug(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public onFailure(Lokhttp3/Call;Ljava/io/IOException;)V
    .locals 1

    const-string v0, "call"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "e"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lokhttp3/Call;->isCanceled()Z

    move-result p1

    if-eqz p1, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, LQ71;->a:Ljava/lang/Object;

    check-cast p1, Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;->onError(Ljava/lang/String;)V

    return-void
.end method

.method public onInstallReferrerRead(Lcom/adjust/sdk/ReferrerDetails;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/ActivityHandler;

    invoke-virtual {v0, p1, p2}, Lcom/adjust/sdk/ActivityHandler;->sendInstallReferrer(Lcom/adjust/sdk/ReferrerDetails;Ljava/lang/String;)V

    return-void
.end method

.method public onResponse(Lokhttp3/Call;Lokhttp3/Response;)V
    .locals 7

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;

    const-string v1, "call"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "response"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Lokhttp3/Response;->-deprecated_headers()Lokhttp3/Headers;

    move-result-object p1

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {p1}, Lokhttp3/Headers;->names()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {p1, v3}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Lokhttp3/Response;->-deprecated_code()I

    move-result p1

    invoke-virtual {v0, p1, v1}, Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;->onHeaders(ILjava/util/Map;)V

    :try_start_0
    invoke-virtual {p2}, Lokhttp3/Response;->-deprecated_body()Lokhttp3/ResponseBody;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p2, 0x0

    if-eqz p1, :cond_2

    :try_start_1
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    move-result-object v1

    const/16 v2, 0x400

    new-array v2, v2, [B
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_1
    :try_start_2
    invoke-virtual {v1, v2}, Ljava/io/InputStream;->read([B)I

    move-result v3

    const/4 v4, -0x1

    if-eq v3, v4, :cond_1

    new-instance v4, Ljava/lang/String;

    sget-object v5, Lfw;->a:Ljava/nio/charset/Charset;

    const/4 v6, 0x0

    invoke-direct {v4, v2, v6, v3, v5}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    invoke-virtual {v0, v4}, Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;->onData(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p2

    goto :goto_2

    :cond_1
    :try_start_3
    invoke-static {v1, p2}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception p2

    goto :goto_4

    :goto_2
    :try_start_4
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception v2

    :try_start_5
    invoke-static {v1, p2}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v2

    :cond_2
    :goto_3
    invoke-virtual {v0}, Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;->onCompletion()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    invoke-static {p1, p2}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0

    return-void

    :catch_0
    move-exception p1

    goto :goto_5

    :goto_4
    :try_start_7
    throw p2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    :catchall_3
    move-exception v1

    :try_start_8
    invoke-static {p1, p2}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v1
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0

    :goto_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;->onError(Ljava/lang/String;)V

    return-void
.end method

.method public onThirdPartySharingSettingsRead(Lcom/adjust/sdk/AdjustThirdPartySharingResult;)V
    .locals 1

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/Callback;

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/adjust/sdk/AdjustThirdPartySharingResult;->getThirdPartySharingSettingsJson()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public p(Landroid/content/Context;Ljava/lang/String;Ljava/io/InputStream;Ljava/lang/String;Ljava/lang/String;)LOU0;
    .locals 6

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LK71;

    if-nez p4, :cond_0

    const-string p4, "application/json"

    :cond_0
    const-string v1, "application/zip"

    invoke-virtual {p4, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_6

    const-string v1, "application/x-zip"

    invoke-virtual {p4, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_6

    const-string v1, "application/x-zip-compressed"

    invoke-virtual {p4, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_6

    const-string v1, "\\?"

    invoke-virtual {p2, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    aget-object v3, v3, v4

    const-string v5, ".lottie"

    invoke-virtual {v3, v5}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_1

    :cond_1
    const-string p1, "application/gzip"

    invoke-virtual {p4, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_4

    const-string p1, "application/x-gzip"

    invoke-virtual {p4, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_4

    invoke-virtual {p2, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    aget-object p1, p1, v4

    const-string p4, ".tgs"

    invoke-virtual {p1, p4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    invoke-static {}, LAS0;->a()V

    sget-object p1, LW60;->b:LW60;

    if-eqz p5, :cond_3

    invoke-virtual {v0, p2, p3, p1}, LK71;->B(Ljava/lang/String;Ljava/io/InputStream;LW60;)Ljava/io/File;

    move-result-object p3

    new-instance p4, Ljava/io/FileInputStream;

    invoke-virtual {p3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p4, p3}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V

    invoke-static {p4, p3}, Lio/sentry/config/a;->i(Ljava/io/FileInputStream;Ljava/lang/String;)Ljava/io/FileInputStream;

    move-result-object p3

    invoke-static {p3, p2}, LzU0;->d(Ljava/io/InputStream;Ljava/lang/String;)LOU0;

    move-result-object p3

    goto :goto_4

    :cond_3
    invoke-static {p3, v2}, LzU0;->d(Ljava/io/InputStream;Ljava/lang/String;)LOU0;

    move-result-object p3

    goto :goto_4

    :cond_4
    :goto_0
    invoke-static {}, LAS0;->a()V

    sget-object p1, LW60;->d:LW60;

    if-eqz p5, :cond_5

    invoke-virtual {v0, p2, p3, p1}, LK71;->B(Ljava/lang/String;Ljava/io/InputStream;LW60;)Ljava/io/File;

    move-result-object p3

    new-instance p4, Ljava/util/zip/GZIPInputStream;

    invoke-static {p3, p3}, LMm1;->i(Ljava/io/File;Ljava/io/File;)Ljava/io/FileInputStream;

    move-result-object p3

    invoke-direct {p4, p3}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V

    invoke-static {p4, p2}, LzU0;->d(Ljava/io/InputStream;Ljava/lang/String;)LOU0;

    move-result-object p3

    goto :goto_4

    :cond_5
    new-instance p4, Ljava/util/zip/GZIPInputStream;

    invoke-direct {p4, p3}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V

    invoke-static {p4, v2}, LzU0;->d(Ljava/io/InputStream;Ljava/lang/String;)LOU0;

    move-result-object p3

    goto :goto_4

    :cond_6
    :goto_1
    invoke-static {}, LAS0;->a()V

    sget-object p4, LW60;->c:LW60;

    if-eqz p5, :cond_7

    invoke-virtual {v0, p2, p3, p4}, LK71;->B(Ljava/lang/String;Ljava/io/InputStream;LW60;)Ljava/io/File;

    move-result-object p3

    new-instance v1, Ljava/util/zip/ZipInputStream;

    invoke-static {p3, p3}, LMm1;->i(Ljava/io/File;Ljava/io/File;)Ljava/io/FileInputStream;

    move-result-object p3

    invoke-direct {v1, p3}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V

    invoke-static {p1, v1, p2}, LzU0;->g(Landroid/content/Context;Ljava/util/zip/ZipInputStream;Ljava/lang/String;)LOU0;

    move-result-object p1

    :goto_2
    move-object p3, p1

    goto :goto_3

    :cond_7
    new-instance v1, Ljava/util/zip/ZipInputStream;

    invoke-direct {v1, p3}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V

    invoke-static {p1, v1, v2}, LzU0;->g(Landroid/content/Context;Ljava/util/zip/ZipInputStream;Ljava/lang/String;)LOU0;

    move-result-object p1

    goto :goto_2

    :goto_3
    move-object p1, p4

    :goto_4
    if-eqz p5, :cond_8

    iget-object p4, p3, LOU0;->a:LuU0;

    if-eqz p4, :cond_8

    const/4 p4, 0x1

    invoke-static {p2, p1, p4}, LK71;->q(Ljava/lang/String;LW60;Z)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/io/File;

    invoke-virtual {v0}, LK71;->v()Ljava/io/File;

    move-result-object p4

    invoke-direct {p2, p4, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    const-string p4, ".temp"

    const-string p5, ""

    invoke-virtual {p1, p4, p5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    new-instance p4, Ljava/io/File;

    invoke-direct {p4, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p4}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result p1

    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    invoke-static {}, LAS0;->a()V

    if-nez p1, :cond_8

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p5, "Unable to rename cache file "

    invoke-direct {p1, p5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " to "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "."

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LAS0;->b(Ljava/lang/String;)V

    :cond_8
    return-object p3
.end method

.method public q(Lo41;Lkx;Lo41;)V
    .locals 0

    return-void
.end method

.method public bridge synthetic r(LWe0;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p2, Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1, p2}, LQ71;->L(LWe0;Ljava/lang/StringBuilder;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public s(Lo11;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    move-object v1, p2

    check-cast v1, Ljava/lang/StringBuilder;

    iget-object p2, p0, LQ71;->a:Ljava/lang/Object;

    check-cast p2, LBR;

    iget-object v0, p2, LBR;->a:LER;

    invoke-interface {p1}, Ldx;->b()Lmx;

    move-result-object v2

    sget-object v3, Lmx;->d:Lmx;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-ne v2, v3, :cond_0

    move v2, v5

    goto :goto_0

    :cond_0
    move v2, v4

    :goto_0
    invoke-virtual {p2}, LBR;->r()Z

    move-result v3

    const/4 v6, 0x0

    const-string v7, "companion object"

    const-string v8, "getVisibility(...)"

    if-nez v3, :cond_12

    invoke-interface {p1}, Ldx;->Q()Ljava/util/List;

    move-result-object v3

    const-string v9, "getContextReceivers(...)"

    invoke-static {v3, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, v3, v1}, LBR;->C(Ljava/util/List;Ljava/lang/StringBuilder;)V

    invoke-virtual {p2, v1, p1, v6}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    if-nez v2, :cond_1

    invoke-interface {p1}, Ldx;->getVisibility()LJR;

    move-result-object v3

    invoke-static {v3, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, v3, v1}, LBR;->g0(LJR;Ljava/lang/StringBuilder;)Z

    :cond_1
    invoke-interface {p1}, Ldx;->b()Lmx;

    move-result-object v3

    sget-object v9, Lmx;->b:Lmx;

    if-ne v3, v9, :cond_2

    invoke-interface {p1}, Ldx;->k()LN01;

    move-result-object v3

    sget-object v9, LN01;->e:LN01;

    if-eq v3, v9, :cond_4

    :cond_2
    invoke-interface {p1}, Ldx;->b()Lmx;

    move-result-object v3

    invoke-virtual {v3}, Lmx;->a()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {p1}, Ldx;->k()LN01;

    move-result-object v3

    sget-object v9, LN01;->b:LN01;

    if-eq v3, v9, :cond_4

    :cond_3
    invoke-interface {p1}, Ldx;->k()LN01;

    move-result-object v3

    const-string v9, "getModality(...)"

    invoke-static {v3, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LBR;->v(LQY0;)LN01;

    move-result-object v9

    invoke-virtual {p2, v3, v1, v9}, LBR;->L(LN01;Ljava/lang/StringBuilder;LN01;)V

    :cond_4
    invoke-virtual {p2, p1, v1}, LBR;->K(LQY0;Ljava/lang/StringBuilder;)V

    invoke-virtual {p2}, LBR;->q()Ljava/util/Set;

    move-result-object v3

    sget-object v9, LCR;->h:LCR;

    invoke-interface {v3, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {p1}, LAx;->r()Z

    move-result v3

    if-eqz v3, :cond_5

    move v3, v5

    goto :goto_1

    :cond_5
    move v3, v4

    :goto_1
    const-string v9, "inner"

    invoke-virtual {p2, v1, v3, v9}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    invoke-virtual {p2}, LBR;->q()Ljava/util/Set;

    move-result-object v3

    sget-object v9, LCR;->j:LCR;

    invoke-interface {v3, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {p1}, Ldx;->p0()Z

    move-result v3

    if-eqz v3, :cond_6

    move v3, v5

    goto :goto_2

    :cond_6
    move v3, v4

    :goto_2
    const-string v9, "data"

    invoke-virtual {p2, v1, v3, v9}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    invoke-virtual {p2}, LBR;->q()Ljava/util/Set;

    move-result-object v3

    sget-object v9, LCR;->k:LCR;

    invoke-interface {v3, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {p1}, Ldx;->isInline()Z

    move-result v3

    if-eqz v3, :cond_7

    move v3, v5

    goto :goto_3

    :cond_7
    move v3, v4

    :goto_3
    const-string v9, "inline"

    invoke-virtual {p2, v1, v3, v9}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    invoke-virtual {p2}, LBR;->q()Ljava/util/Set;

    move-result-object v3

    sget-object v9, LCR;->q:LCR;

    invoke-interface {v3, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {p1}, Ldx;->l()Z

    move-result v3

    if-eqz v3, :cond_8

    move v3, v5

    goto :goto_4

    :cond_8
    move v3, v4

    :goto_4
    const-string v9, "value"

    invoke-virtual {p2, v1, v3, v9}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    invoke-virtual {p2}, LBR;->q()Ljava/util/Set;

    move-result-object v3

    sget-object v9, LCR;->p:LCR;

    invoke-interface {v3, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {p1}, Ldx;->V()Z

    move-result v3

    if-eqz v3, :cond_9

    move v3, v5

    goto :goto_5

    :cond_9
    move v3, v4

    :goto_5
    const-string v9, "fun"

    invoke-virtual {p2, v1, v3, v9}, LBR;->N(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    instance-of v3, p1, Lag2;

    if-eqz v3, :cond_a

    const-string v3, "typealias"

    goto :goto_6

    :cond_a
    invoke-interface {p1}, Ldx;->S()Z

    move-result v3

    if-eqz v3, :cond_b

    move-object v3, v7

    goto :goto_6

    :cond_b
    invoke-interface {p1}, Ldx;->b()Lmx;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    if-eqz v3, :cond_11

    if-eq v3, v5, :cond_10

    const/4 v9, 0x2

    if-eq v3, v9, :cond_f

    const/4 v9, 0x3

    if-eq v3, v9, :cond_e

    const/4 v9, 0x4

    if-eq v3, v9, :cond_d

    const/4 v9, 0x5

    if-ne v3, v9, :cond_c

    const-string v3, "object"

    goto :goto_6

    :cond_c
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_d
    const-string v3, "annotation class"

    goto :goto_6

    :cond_e
    const-string v3, "enum entry"

    goto :goto_6

    :cond_f
    const-string v3, "enum class"

    goto :goto_6

    :cond_10
    const-string v3, "interface"

    goto :goto_6

    :cond_11
    const-string v3, "class"

    :goto_6
    invoke-virtual {p2, v3}, LBR;->I(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_12
    invoke-static {p1}, LGR;->l(LlM;)Z

    move-result v3

    if-nez v3, :cond_14

    invoke-virtual {p2}, LBR;->r()Z

    move-result v3

    if-nez v3, :cond_13

    invoke-static {v1}, LBR;->W(Ljava/lang/StringBuilder;)V

    :cond_13
    invoke-virtual {p2, p1, v1, v5}, LBR;->P(LlM;Ljava/lang/StringBuilder;Z)V

    goto :goto_7

    :cond_14
    iget-object v3, v0, LER;->G:Lwp;

    sget-object v9, LER;->Y:[LqF0;

    const/16 v10, 0x1f

    aget-object v9, v9, v10

    invoke-virtual {v3, v0, v9}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    const-string v9, "getName(...)"

    if-eqz v3, :cond_16

    invoke-virtual {p2}, LBR;->r()Z

    move-result v3

    if-eqz v3, :cond_15

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_15
    invoke-static {v1}, LBR;->W(Ljava/lang/StringBuilder;)V

    invoke-interface {p1}, LlM;->f()LlM;

    move-result-object v3

    if-eqz v3, :cond_16

    const-string v7, "of "

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v3}, LlM;->getName()Lo41;

    move-result-object v3

    invoke-static {v3, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, v3, v4}, LBR;->O(Lo41;Z)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_16
    invoke-virtual {p2}, LBR;->u()Z

    move-result v3

    if-nez v3, :cond_17

    invoke-interface {p1}, LlM;->getName()Lo41;

    move-result-object v3

    sget-object v7, LfY1;->b:Lo41;

    invoke-static {v3, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_19

    :cond_17
    invoke-virtual {p2}, LBR;->r()Z

    move-result v3

    if-nez v3, :cond_18

    invoke-static {v1}, LBR;->W(Ljava/lang/StringBuilder;)V

    :cond_18
    invoke-interface {p1}, LlM;->getName()Lo41;

    move-result-object v3

    invoke-static {v3, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, v3, v5}, LBR;->O(Lo41;Z)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_19
    :goto_7
    if-eqz v2, :cond_1a

    goto/16 :goto_9

    :cond_1a
    invoke-interface {p1}, Ldx;->i()Ljava/util/List;

    move-result-object v7

    const-string v2, "getDeclaredTypeParameters(...)"

    invoke-static {v7, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, v7, v1, v4}, LBR;->c0(Ljava/util/List;Ljava/lang/StringBuilder;Z)V

    invoke-virtual {p2, p1, v1}, LBR;->A(LAx;Ljava/lang/StringBuilder;)V

    invoke-interface {p1}, Ldx;->b()Lmx;

    move-result-object v2

    invoke-virtual {v2}, Lmx;->a()Z

    move-result v2

    if-nez v2, :cond_1b

    iget-object v2, v0, LER;->i:Lwp;

    sget-object v3, LER;->Y:[LqF0;

    const/4 v4, 0x7

    aget-object v3, v3, v4

    invoke-virtual {v2, v0, v3}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1b

    invoke-interface {p1}, Ldx;->v()LYw;

    move-result-object v2

    if-eqz v2, :cond_1b

    const-string v3, " "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1, v2, v6}, LBR;->y(Ljava/lang/StringBuilder;Lrd;LPd;)V

    move-object v3, v2

    check-cast v3, LYe0;

    invoke-virtual {v3}, LYe0;->getVisibility()LJR;

    move-result-object v4

    invoke-static {v4, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, v4, v1}, LBR;->g0(LJR;Ljava/lang/StringBuilder;)Z

    const-string v4, "constructor"

    invoke-virtual {p2, v4}, LBR;->I(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, LYe0;->z()Ljava/util/List;

    move-result-object v3

    const-string v4, "getValueParameters(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v2}, Lkt;->X()Z

    move-result v2

    invoke-virtual {p2, v3, v2, v1}, LBR;->f0(Ljava/util/Collection;ZLjava/lang/StringBuilder;)V

    :cond_1b
    iget-object v2, v0, LER;->x:Lwp;

    sget-object v3, LER;->Y:[LqF0;

    const/16 v4, 0x16

    aget-object v3, v3, v4

    invoke-virtual {v2, v0, v3}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1c

    goto :goto_8

    :cond_1c
    invoke-interface {p1}, Ldx;->h()LKU1;

    move-result-object v0

    invoke-static {v0}, LhI0;->F(LtI0;)Z

    move-result v0

    if-eqz v0, :cond_1d

    goto :goto_8

    :cond_1d
    invoke-interface {p1}, Lzx;->o()Lig2;

    move-result-object p1

    invoke-interface {p1}, Lig2;->b()Ljava/util/Collection;

    move-result-object p1

    const-string v0, "getSupertypes(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1f

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v0

    if-ne v0, v5, :cond_1e

    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LtI0;

    invoke-static {v0}, LhI0;->y(LtI0;)Z

    move-result v0

    if-eqz v0, :cond_1e

    goto :goto_8

    :cond_1e
    invoke-static {v1}, LBR;->W(Ljava/lang/StringBuilder;)V

    const-string v0, ": "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object v0, p1

    check-cast v0, Ljava/lang/Iterable;

    new-instance v5, LAR;

    const/4 p1, 0x1

    invoke-direct {v5, p2, p1}, LAR;-><init>(LBR;I)V

    const/16 v6, 0x3c

    const-string v2, ", "

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v0 .. v6}, Ltz;->W0(Ljava/lang/Iterable;Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    :cond_1f
    :goto_8
    invoke-virtual {p2, v7, v1}, LBR;->h0(Ljava/util/List;Ljava/lang/StringBuilder;)V

    :goto_9
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public t(LVj1;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p2, Ljava/lang/StringBuilder;

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LBR;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p1, LVj1;->f:LRc0;

    const-string v2, "package-fragment"

    invoke-virtual {v0, v2}, LBR;->I(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, LRc0;->a:LSc0;

    const-string v2, "fqName"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LSc0;->e(LSc0;)Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Lpe0;->O(Ljava/util/List;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LBR;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_0

    const-string v2, " "

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    iget-object v1, v0, LBR;->a:LER;

    invoke-virtual {v1}, LER;->n()Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, " in "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, LVj1;->H0()Ls11;

    move-result-object p1

    const/4 v1, 0x0

    invoke-virtual {v0, p1, p2, v1}, LBR;->P(LlM;Ljava/lang/StringBuilder;Z)V

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public u(Lkx;Lo41;)LlI0;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public v()Lb02;
    .locals 1

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb02;

    return-object v0
.end method

.method public w(FFFF)V
    .locals 9

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LHS;

    invoke-virtual {v0}, LHS;->B()Ltu;

    move-result-object v1

    invoke-virtual {v0}, LHS;->G()J

    move-result-wide v2

    const/16 v4, 0x20

    shr-long/2addr v2, v4

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    add-float/2addr p3, p1

    sub-float/2addr v2, p3

    invoke-virtual {v0}, LHS;->G()J

    move-result-wide v5

    const-wide v7, 0xffffffffL

    and-long/2addr v5, v7

    long-to-int p3, v5

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    add-float/2addr p4, p2

    sub-float/2addr p3, p4

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p4

    int-to-long v2, p4

    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p3

    int-to-long p3, p3

    shl-long/2addr v2, v4

    and-long/2addr p3, v7

    or-long/2addr p3, v2

    shr-long v2, p3, v4

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const/4 v3, 0x0

    cmpl-float v2, v2, v3

    if-ltz v2, :cond_0

    and-long v4, p3, v7

    long-to-int v2, v4

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    cmpl-float v2, v2, v3

    if-ltz v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-nez v2, :cond_1

    const-string v2, "Width and height must be greater than or equal to zero"

    invoke-static {v2}, Lrw0;->a(Ljava/lang/String;)V

    :cond_1
    invoke-virtual {v0, p3, p4}, LHS;->V(J)V

    invoke-interface {v1, p1, p2}, Ltu;->f(FF)V

    return-void
.end method

.method public y(FFJ)V
    .locals 5

    iget-object v0, p0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LHS;

    invoke-virtual {v0}, LHS;->B()Ltu;

    move-result-object v0

    const/16 v1, 0x20

    shr-long v1, p3, v1

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const-wide v3, 0xffffffffL

    and-long/2addr p3, v3

    long-to-int p3, p3

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p4

    invoke-interface {v0, v2, p4}, Ltu;->f(FF)V

    invoke-interface {v0, p1, p2}, Ltu;->a(FF)V

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    neg-float p1, p1

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p2

    neg-float p2, p2

    invoke-interface {v0, p1, p2}, Ltu;->f(FF)V

    return-void
.end method

.method public z(I)Ljava/util/ArrayList;
    .locals 22

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    move-object/from16 v1, p0

    iget-object v2, v1, LQ71;->a:Ljava/lang/Object;

    check-cast v2, LHK0;

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v3}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v4

    move-object v10, v4

    goto :goto_0

    :cond_0
    const/4 v10, 0x0

    :goto_0
    invoke-static {v3}, LeM;->c0(LOW1;)LOW1;

    move-result-object v11

    :try_start_0
    iget-boolean v4, v2, LHK0;->b:Z

    if-eqz v4, :cond_1

    iget-object v4, v2, LHK0;->c:LwK0;

    :goto_1
    move-object v9, v4

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_4

    :cond_1
    iget-object v4, v2, LHK0;->e:LOl1;

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LwK0;

    goto :goto_1

    :goto_2
    if-eqz v9, :cond_2

    new-instance v6, LWE1;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    const/4 v4, 0x1

    iput v4, v6, LWE1;->a:I

    iget-object v4, v9, LwK0;->k:Lkotlin/jvm/functions/Function1;

    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-interface {v4, v7}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v7, v4

    check-cast v7, Ljava/util/List;

    move-object v4, v7

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v12

    const/4 v4, 0x0

    move v13, v4

    :goto_3
    if-ge v13, v12, :cond_2

    invoke-interface {v7, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lkotlin/Pair;

    iget-object v14, v2, LHK0;->o:LSL0;

    iget-object v8, v4, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v15

    iget-object v4, v4, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v4, LqE;

    move-object/from16 v16, v6

    iget-wide v5, v4, LqE;->a:J

    sget-object v4, LHK0;->w:LPH1;

    new-instance v19, LiG;

    move-wide/from16 v20, v5

    move-object/from16 v6, v16

    move-wide/from16 v16, v20

    move/from16 v8, p1

    move-object/from16 v4, v19

    const/4 v5, 0x0

    invoke-direct/range {v4 .. v9}, LiG;-><init>(Ljava/util/ArrayList;LWE1;Ljava/util/List;ILwK0;)V

    move-object/from16 v19, v4

    const/16 v18, 0x0

    invoke-virtual/range {v14 .. v19}, LSL0;->a(IJZLkotlin/jvm/functions/Function1;)LRL0;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v13, v13, 0x1

    goto :goto_3

    :cond_2
    invoke-static {v3, v11, v10}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    return-object v0

    :goto_4
    invoke-static {v3, v11, v10}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw v0
.end method
