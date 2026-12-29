.class public final Ltd1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lvd1;
.implements LXo1;
.implements LIX1;
.implements LGT1;
.implements LCy;
.implements LW01;
.implements LCB2;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Ltd1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final c(IJ)I
    .locals 1

    sget v0, LDc2;->b:I

    mul-int/lit8 p0, p0, 0xf

    shr-long p0, p1, p0

    long-to-int p0, p0

    and-int/lit16 p0, p0, 0x7fff

    return p0
.end method

.method public static e(Ljava/lang/String;Loc0;I)Landroid/graphics/Typeface;
    .locals 2

    if-nez p2, :cond_1

    sget-object v0, Loc0;->e:Loc0;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    sget-object p0, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    return-object p0

    :cond_1
    const/4 v0, 0x0

    if-nez p0, :cond_2

    sget-object p0, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    goto :goto_0

    :cond_2
    invoke-static {p0, v0}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p0

    :goto_0
    iget p1, p1, Loc0;->a:I

    const/4 v1, 0x1

    if-ne p2, v1, :cond_3

    move v0, v1

    :cond_3
    invoke-static {p0, p1, v0}, LFo1;->d(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    move-result-object p0

    return-object p0
.end method

.method public static g(Landroid/view/View;)LPp1;
    .locals 1

    instance-of v0, p0, LuB1;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, LuB1;

    invoke-interface {v0}, LuB1;->getPointerEvents()LOp1;

    move-result-object v0

    goto :goto_0

    :cond_0
    sget-object v0, LOp1;->e:LOp1;

    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    move-result p0

    if-nez p0, :cond_2

    sget-object p0, LOp1;->e:LOp1;

    if-ne v0, p0, :cond_1

    sget-object p0, LPp1;->b:LPp1;

    return-object p0

    :cond_1
    sget-object p0, LOp1;->d:LOp1;

    if-ne v0, p0, :cond_2

    sget-object p0, LPp1;->a:LPp1;

    return-object p0

    :cond_2
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    if-eqz p0, :cond_6

    const/4 v0, 0x1

    if-eq p0, v0, :cond_5

    const/4 v0, 0x2

    if-eq p0, v0, :cond_4

    const/4 v0, 0x3

    if-ne p0, v0, :cond_3

    sget-object p0, LPp1;->d:LPp1;

    return-object p0

    :cond_3
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_4
    sget-object p0, LPp1;->c:LPp1;

    return-object p0

    :cond_5
    sget-object p0, LPp1;->b:LPp1;

    return-object p0

    :cond_6
    sget-object p0, LPp1;->a:LPp1;

    return-object p0
.end method

.method public static h(IIII)J
    .locals 3

    and-int/lit16 p0, p0, 0x7fff

    int-to-long v0, p0

    and-int/lit16 p0, p1, 0x7fff

    int-to-long p0, p0

    const/16 v2, 0xf

    shl-long/2addr p0, v2

    or-long/2addr p0, v0

    and-int/lit16 p2, p2, 0x7fff

    int-to-long v0, p2

    const/16 p2, 0x1e

    shl-long/2addr v0, p2

    or-long/2addr p0, v0

    and-int/lit16 p2, p3, 0x7fff

    int-to-long p2, p2

    const/16 v0, 0x2d

    shl-long/2addr p2, v0

    or-long/2addr p0, p2

    const-wide/high16 p2, -0x8000000000000000L

    or-long/2addr p0, p2

    return-wide p0
.end method


# virtual methods
.method public A(I)I
    .locals 0

    return p1
.end method

.method public G(LTs;)LV01;
    .locals 3

    new-instance v0, Ls12;

    const-class v1, LCh0;

    const-class v2, Ljava/io/InputStream;

    invoke-virtual {p1, v1, v2}, LTs;->Q(Ljava/lang/Class;Ljava/lang/Class;)LV01;

    move-result-object p1

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, Ls12;-><init>(LV01;I)V

    return-object v0
.end method

.method public N(I)I
    .locals 0

    return p1
.end method

.method public a(Lp22;)Ly90;
    .locals 2

    new-instance v0, LTZ1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LTZ1;-><init>(Lp22;LyF;)V

    new-instance p1, LfK;

    invoke-direct {p1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object p1
.end method

.method public b(Loc0;I)Landroid/graphics/Typeface;
    .locals 1

    const/4 v0, 0x0

    invoke-static {v0, p1, p2}, Ltd1;->e(Ljava/lang/String;Loc0;I)Landroid/graphics/Typeface;

    move-result-object p1

    return-object p1
.end method

.method public d(Lcg0;Loc0;I)Landroid/graphics/Typeface;
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "sans-serif"

    invoke-static {p1, p2, p3}, Ltd1;->e(Ljava/lang/String;Loc0;I)Landroid/graphics/Typeface;

    move-result-object p1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, Ltd1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    const-string v0, "SharingStarted.Lazily"

    return-object v0

    :pswitch_1
    const-string v0, "NO_SOURCE"

    return-object v0

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public zza(Landroid/os/IBinder;)Ljava/lang/Object;
    .locals 3

    sget v0, LAB2;->a:I

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    const-string v0, "com.google.android.play.core.hsdp.protocol.IHpoaService"

    invoke-interface {p1, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v1

    instance-of v2, v1, LIB2;

    if-eqz v2, :cond_1

    check-cast v1, LIB2;

    return-object v1

    :cond_1
    new-instance v1, LhB2;

    invoke-direct {v1, p1, v0}, Lcom/google/android/gms/internal/playcore_hsdp/zza;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    return-object v1
.end method
