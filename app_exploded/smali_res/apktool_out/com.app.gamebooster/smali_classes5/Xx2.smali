.class public LXx2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LBd;
.implements LLd;
.implements Lio/sentry/metrics/a;


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LXD0;LqL0;)V
    .locals 1

    const-string v0, "viewClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LXx2;->a:Ljava/lang/Object;

    .line 5
    iput-object p2, p0, LXx2;->b:Ljava/lang/Object;

    .line 6
    invoke-interface {p1}, LXD0;->i()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LXx2;->c:Ljava/lang/Object;

    .line 7
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LXx2;->d:Ljava/lang/Object;

    .line 8
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LXx2;->e:Ljava/lang/Object;

    .line 9
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LXx2;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LZ81;LsM1;LXD0;LLv1;Lwl1;)V
    .locals 1

    const-string v0, "logger"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "clazz"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object p1, p0, LXx2;->a:Ljava/lang/Object;

    .line 12
    iput-object p2, p0, LXx2;->b:Ljava/lang/Object;

    .line 13
    iput-object p3, p0, LXx2;->c:Ljava/lang/Object;

    .line 14
    iput-object p4, p0, LXx2;->d:Ljava/lang/Object;

    .line 15
    iput-object p5, p0, LXx2;->e:Ljava/lang/Object;

    .line 16
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "t:\'"

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p3}, LYD0;->a(LXD0;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\' - q:\'"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p2, 0x27

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LXx2;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/speedchecker/android/sdk/Room/AppDatabase;)V
    .locals 2

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    iput-object p1, p0, LXx2;->a:Ljava/lang/Object;

    .line 25
    new-instance v0, LiR;

    .line 26
    invoke-direct {v0, p1}, LiR;-><init>(LuJ1;)V

    .line 27
    iput-object v0, p0, LXx2;->b:Ljava/lang/Object;

    .line 28
    new-instance v0, Lrv2;

    const/4 v1, 0x1

    .line 29
    invoke-direct {v0, p1, v1}, Lrv2;-><init>(LuJ1;I)V

    .line 30
    iput-object v0, p0, LXx2;->c:Ljava/lang/Object;

    .line 31
    new-instance v0, LK42;

    const/16 v1, 0x14

    .line 32
    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    .line 33
    iput-object v0, p0, LXx2;->d:Ljava/lang/Object;

    .line 34
    new-instance v0, LK42;

    const/16 v1, 0x15

    .line 35
    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    .line 36
    iput-object v0, p0, LXx2;->e:Ljava/lang/Object;

    .line 37
    new-instance v0, LK42;

    const/16 v1, 0x16

    .line 38
    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    .line 39
    iput-object v0, p0, LXx2;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lio/sentry/android/core/SentryAndroidOptions;LjG0;)V
    .locals 2

    .line 40
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 41
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, LXx2;->e:Ljava/lang/Object;

    .line 42
    new-instance v0, Lio/sentry/W1;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Lio/sentry/W1;-><init>(I)V

    iput-object v0, p0, LXx2;->f:Ljava/lang/Object;

    .line 43
    iput-object p1, p0, LXx2;->a:Ljava/lang/Object;

    .line 44
    iput-object p2, p0, LXx2;->b:Ljava/lang/Object;

    .line 45
    new-instance p2, Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-direct {p2}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    iput-object p2, p0, LXx2;->c:Ljava/lang/Object;

    .line 46
    new-instance p2, Lio/sentry/m2;

    invoke-direct {p2, p1}, Lio/sentry/m2;-><init>(Lio/sentry/U2;)V

    iput-object p2, p0, LXx2;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p1, p0, LXx2;->b:Ljava/lang/Object;

    .line 19
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    iput-object p1, p0, LXx2;->c:Ljava/lang/Object;

    .line 20
    iput-object p2, p0, LXx2;->e:Ljava/lang/Object;

    .line 21
    iput-object p3, p0, LXx2;->f:Ljava/lang/Object;

    .line 22
    iput-object p4, p0, LXx2;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p3, p4, p5}, LXx2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 2
    iput-object p2, p0, LXx2;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>([Z[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V
    .locals 0

    .line 47
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LXx2;->a:Ljava/lang/Object;

    iput-object p2, p0, LXx2;->b:Ljava/lang/Object;

    iput-object p3, p0, LXx2;->c:Ljava/lang/Object;

    iput-object p4, p0, LXx2;->d:Ljava/lang/Object;

    iput-object p5, p0, LXx2;->e:Ljava/lang/Object;

    iput-object p6, p0, LXx2;->f:Ljava/lang/Object;

    return-void
.end method

.method public static F(ILandroid/content/Context;)Landroid/content/res/ColorStateList;
    .locals 6

    const v0, 0x7f040130

    invoke-static {v0, p1}, LR92;->c(ILandroid/content/Context;)I

    move-result v0

    const v1, 0x7f04012b

    invoke-static {v1, p1}, LR92;->b(ILandroid/content/Context;)I

    move-result p1

    sget-object v1, LR92;->b:[I

    sget-object v2, LR92;->d:[I

    invoke-static {v0, p0}, LVz;->c(II)I

    move-result v3

    sget-object v4, LR92;->c:[I

    invoke-static {v0, p0}, LVz;->c(II)I

    move-result v0

    sget-object v5, LR92;->f:[I

    filled-new-array {v1, v2, v4, v5}, [[I

    move-result-object v1

    filled-new-array {p1, v3, v0, p0}, [I

    move-result-object p0

    new-instance p1, Landroid/content/res/ColorStateList;

    invoke-direct {p1, v1, p0}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    return-object p1
.end method

.method public static synthetic H(LXx2;LG;LcZ0;Ljava/lang/Boolean;ZI)Ljava/util/List;
    .locals 9

    and-int/lit8 v0, p5, 0x4

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move v5, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    move v5, v0

    :goto_0
    and-int/lit8 v0, p5, 0x10

    if-eqz v0, :cond_1

    const/4 p3, 0x0

    :cond_1
    move-object v7, p3

    and-int/lit8 p3, p5, 0x20

    if-eqz p3, :cond_2

    move v8, v1

    goto :goto_1

    :cond_2
    move v8, p4

    :goto_1
    const/4 v6, 0x0

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    invoke-virtual/range {v2 .. v8}, LXx2;->G(LG;LcZ0;ZZLjava/lang/Boolean;Z)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static K(LD1;Lq41;LQU1;IZ)LcZ0;
    .locals 6

    const-string v0, "proto"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kind"

    invoke-static {p3, v0}, LxM;->r(ILjava/lang/String;)V

    instance-of v0, p0, LXt1;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    sget-object p3, LFD0;->a:LX40;

    check-cast p0, LXt1;

    invoke-static {p0, p1, p2}, LFD0;->a(LXt1;Lq41;LQU1;)LiD0;

    move-result-object p0

    if-nez p0, :cond_0

    goto/16 :goto_0

    :cond_0
    invoke-static {p0}, LGz0;->K(LFB1;)LcZ0;

    move-result-object p0

    return-object p0

    :cond_1
    instance-of v0, p0, Lku1;

    if-eqz v0, :cond_3

    sget-object p3, LFD0;->a:LX40;

    check-cast p0, Lku1;

    invoke-static {p0, p1, p2}, LFD0;->c(Lku1;Lq41;LQU1;)LiD0;

    move-result-object p0

    if-nez p0, :cond_2

    goto/16 :goto_0

    :cond_2
    invoke-static {p0}, LGz0;->K(LFB1;)LcZ0;

    move-result-object p0

    return-object p0

    :cond_3
    instance-of v0, p0, Lsu1;

    if-eqz v0, :cond_9

    move-object v0, p0

    check-cast v0, LOf0;

    sget-object v2, LED0;->d:LRf0;

    const-string v3, "propertySignature"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v2}, LC90;->L(LOf0;LRf0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LyD0;

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    invoke-static {p3}, LLz;->A(I)I

    move-result p3

    const/4 v2, 0x1

    if-eq p3, v2, :cond_8

    const/4 p0, 0x2

    if-eq p3, p0, :cond_7

    const/4 p0, 0x3

    if-eq p3, p0, :cond_5

    goto :goto_0

    :cond_5
    iget p0, v0, LyD0;->b:I

    const/16 p2, 0x8

    and-int/2addr p0, p2

    if-ne p0, p2, :cond_6

    iget-object p0, v0, LyD0;->f:LwD0;

    const-string p2, "getSetter(...)"

    invoke-static {p0, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget p2, p0, LwD0;->c:I

    invoke-interface {p1, p2}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p2

    iget p0, p0, LwD0;->d:I

    invoke-interface {p1, p0}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p0

    new-instance p1, LcZ0;

    invoke-virtual {p2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, LcZ0;-><init>(Ljava/lang/String;)V

    return-object p1

    :cond_6
    return-object v1

    :cond_7
    invoke-virtual {v0}, LyD0;->g()Z

    move-result p0

    if-eqz p0, :cond_9

    iget-object p0, v0, LyD0;->e:LwD0;

    const-string p2, "getGetter(...)"

    invoke-static {p0, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget p2, p0, LwD0;->c:I

    invoke-interface {p1, p2}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p2

    iget p0, p0, LwD0;->d:I

    invoke-interface {p1, p0}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p0

    new-instance p1, LcZ0;

    invoke-virtual {p2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, LcZ0;-><init>(Ljava/lang/String;)V

    return-object p1

    :cond_8
    move-object v0, p0

    check-cast v0, Lsu1;

    const/4 v3, 0x1

    const/4 v4, 0x1

    move-object v1, p1

    move-object v2, p2

    move v5, p4

    invoke-static/range {v0 .. v5}, LR81;->E(Lsu1;Lq41;LQU1;ZZZ)LcZ0;

    move-result-object p0

    return-object p0

    :cond_9
    :goto_0
    return-object v1
.end method

.method public static M(LXH1;Landroid/content/Context;I)Landroid/graphics/drawable/LayerDrawable;
    .locals 4

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p2

    const v0, 0x7f08007f

    invoke-virtual {p0, v0, p1}, LXH1;->c(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    const v1, 0x7f080080

    invoke-virtual {p0, v1, p1}, LXH1;->c(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object p0

    instance-of p1, v0, Landroid/graphics/drawable/BitmapDrawable;

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result p1

    if-ne p1, p2, :cond_0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result p1

    if-ne p1, p2, :cond_0

    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    new-instance p1, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v2

    invoke-direct {p1, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/graphics/Bitmap;)V

    goto :goto_0

    :cond_0
    sget-object p1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {p2, p2, p1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p1

    new-instance v2, Landroid/graphics/Canvas;

    invoke-direct {v2, p1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {v0, v1, v1, p2, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {v0, v2}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    new-instance v0, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v0, p1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/graphics/Bitmap;)V

    new-instance v2, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v2, p1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/graphics/Bitmap;)V

    move-object p1, v2

    :goto_0
    sget-object v2, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    invoke-virtual {p1, v2}, Landroid/graphics/drawable/BitmapDrawable;->setTileModeX(Landroid/graphics/Shader$TileMode;)V

    instance-of v2, p0, Landroid/graphics/drawable/BitmapDrawable;

    if-eqz v2, :cond_1

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v2

    if-ne v2, p2, :cond_1

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v2

    if-ne v2, p2, :cond_1

    check-cast p0, Landroid/graphics/drawable/BitmapDrawable;

    goto :goto_1

    :cond_1
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {p2, p2, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v2

    new-instance v3, Landroid/graphics/Canvas;

    invoke-direct {v3, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {p0, v1, v1, p2, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {p0, v3}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    new-instance p0, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {p0, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/graphics/Bitmap;)V

    :goto_1
    new-instance p2, Landroid/graphics/drawable/LayerDrawable;

    const/4 v2, 0x3

    new-array v2, v2, [Landroid/graphics/drawable/Drawable;

    aput-object v0, v2, v1

    const/4 v0, 0x1

    aput-object p0, v2, v0

    const/4 p0, 0x2

    aput-object p1, v2, p0

    invoke-direct {p2, v2}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    const/high16 p1, 0x1020000

    invoke-virtual {p2, v1, p1}, Landroid/graphics/drawable/LayerDrawable;->setId(II)V

    const p1, 0x102000f

    invoke-virtual {p2, v0, p1}, Landroid/graphics/drawable/LayerDrawable;->setId(II)V

    const p1, 0x102000d

    invoke-virtual {p2, p0, p1}, Landroid/graphics/drawable/LayerDrawable;->setId(II)V

    return-object p2
.end method

.method public static b0(Landroid/graphics/drawable/Drawable;ILandroid/graphics/PorterDuff$Mode;)V
    .locals 0

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p0

    if-nez p2, :cond_0

    sget-object p2, Lqf;->b:Landroid/graphics/PorterDuff$Mode;

    :cond_0
    invoke-static {p1, p2}, Lqf;->c(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuffColorFilter;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    return-void
.end method

.method public static o(Ljava/io/DataInputStream;)LEN;
    .locals 11

    invoke-virtual {p0}, Ljava/io/DataInputStream;->readInt()I

    move-result v0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v0, :cond_2

    invoke-virtual {p0}, Ljava/io/DataInputStream;->readUTF()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0}, Ljava/io/DataInputStream;->readInt()I

    move-result v5

    if-ltz v5, :cond_1

    const/high16 v6, 0xa00000

    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    move-result v7

    sget-object v8, Landroidx/media3/common/util/Util;->EMPTY_BYTE_ARRAY:[B

    move v9, v2

    :goto_1
    if-eq v9, v5, :cond_0

    add-int v10, v9, v7

    invoke-static {v8, v10}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v8

    invoke-virtual {p0, v8, v9, v7}, Ljava/io/DataInputStream;->readFully([BII)V

    sub-int v7, v5, v10

    invoke-static {v7, v6}, Ljava/lang/Math;->min(II)I

    move-result v7

    move v9, v10

    goto :goto_1

    :cond_0
    invoke-virtual {v1, v4, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    new-instance p0, Ljava/io/IOException;

    const-string v0, "Invalid value size: "

    invoke-static {v5, v0}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    new-instance p0, LEN;

    invoke-direct {p0, v1}, LEN;-><init>(Ljava/util/Map;)V

    return-object p0
.end method

.method public static r(LEN;Ljava/io/DataOutputStream;)V
    .locals 2

    iget-object p0, p0, LEN;->b:Ljava/util/Map;

    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->size()I

    move-result v0

    invoke-virtual {p1, v0}, Ljava/io/DataOutputStream;->writeInt(I)V

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/io/DataOutputStream;->writeUTF(Ljava/lang/String;)V

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    array-length v1, v0

    invoke-virtual {p1, v1}, Ljava/io/DataOutputStream;->writeInt(I)V

    invoke-virtual {p1, v0}, Ljava/io/OutputStream;->write([B)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static final u(LXx2;Lo41;Ljava/lang/Object;)LKD;
    .locals 0

    iget-object p0, p0, LXx2;->c:Ljava/lang/Object;

    check-cast p0, Lt11;

    invoke-static {p0, p2}, LeZ;->u(Lt11;Ljava/lang/Object;)LKD;

    move-result-object p0

    if-nez p0, :cond_0

    new-instance p0, Ljava/lang/StringBuilder;

    const-string p2, "Unsupported annotation argument: "

    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "message"

    invoke-static {p0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LY10;

    invoke-direct {p1, p0}, LY10;-><init>(Ljava/lang/String;)V

    return-object p1

    :cond_0
    return-object p0
.end method

.method public static w(I[I)Z
    .locals 4

    array-length v0, p1

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_1

    aget v3, p1, v2

    if-ne v3, p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return v1
.end method


# virtual methods
.method public A(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, LuJ1;

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    iget-object v1, p0, LXx2;->d:Ljava/lang/Object;

    check-cast v1, LK42;

    invoke-virtual {v1}, LG;->a()LA32;

    move-result-object v2

    const/4 v3, 0x1

    invoke-interface {v2, v3, p1}, Ly32;->J(ILjava/lang/String;)V

    invoke-virtual {v0}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v2}, LA32;->n()I

    invoke-virtual {v0}, LuJ1;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, LuJ1;->endTransaction()V

    invoke-virtual {v1, v2}, LG;->l(LA32;)V

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {v0}, LuJ1;->endTransaction()V

    invoke-virtual {v1, v2}, LG;->l(LA32;)V

    throw p1
.end method

.method public varargs B([LGw2;)V
    .locals 6

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, LuJ1;

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual {v0}, LuJ1;->beginTransaction()V

    :try_start_0
    iget-object v1, p0, LXx2;->c:Ljava/lang/Object;

    check-cast v1, Lrv2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "entities"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, LG;->a()LA32;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    array-length v3, p1

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v3, :cond_0

    aget-object v5, p1, v4

    invoke-virtual {v1, v2, v5}, Lrv2;->p(LA32;Ljava/lang/Object;)V

    invoke-interface {v2}, LA32;->n()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :try_start_2
    invoke-virtual {v1, v2}, LG;->l(LA32;)V

    invoke-virtual {v0}, LuJ1;->setTransactionSuccessful()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-virtual {v0}, LuJ1;->endTransaction()V

    return-void

    :catchall_1
    move-exception p1

    goto :goto_2

    :goto_1
    :try_start_3
    invoke-virtual {v1, v2}, LG;->l(LA32;)V

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_2
    invoke-virtual {v0}, LuJ1;->endTransaction()V

    throw p1
.end method

.method public C()LMk;
    .locals 11

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, " transportName"

    goto :goto_0

    :cond_0
    const-string v0, ""

    :goto_0
    iget-object v1, p0, LXx2;->c:Ljava/lang/Object;

    check-cast v1, LH00;

    if-nez v1, :cond_1

    const-string v1, " encodedPayload"

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_1
    iget-object v1, p0, LXx2;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Long;

    if-nez v1, :cond_2

    const-string v1, " eventMillis"

    invoke-static {v0, v1}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_2
    iget-object v1, p0, LXx2;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Long;

    if-nez v1, :cond_3

    const-string v1, " uptimeMillis"

    invoke-static {v0, v1}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_3
    iget-object v1, p0, LXx2;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    if-nez v1, :cond_4

    const-string v1, " autoMetadata"

    invoke-static {v0, v1}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_4
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_5

    new-instance v2, LMk;

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Ljava/lang/String;

    iget-object v0, p0, LXx2;->b:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Ljava/lang/Integer;

    iget-object v0, p0, LXx2;->c:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, LH00;

    iget-object v0, p0, LXx2;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    iget-object v0, p0, LXx2;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    iget-object v0, p0, LXx2;->f:Ljava/lang/Object;

    move-object v10, v0

    check-cast v10, Ljava/util/HashMap;

    invoke-direct/range {v2 .. v10}, LMk;-><init>(Ljava/lang/String;Ljava/lang/Integer;LH00;JJLjava/util/HashMap;)V

    return-object v2

    :cond_5
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Missing required properties:"

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public D()LTn2;
    .locals 10

    iget-object v0, p0, LXx2;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    iget-object v1, p0, LXx2;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-interface {v1}, Ljava/util/Map;->size()I

    move-result v3

    invoke-static {v3}, LgW0;->e0(I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LEi;

    iget-object v3, v3, LEi;->c:LM32;

    if-eqz v3, :cond_0

    invoke-interface {v2, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Required value was null."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-static {v0, v2}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lem;

    sget-object v3, LNv1;->a:LNv1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v3, v2, Lem;->g:LNv1;

    iget-object v3, p0, LXx2;->b:Ljava/lang/Object;

    check-cast v3, LqL0;

    iput-object v3, v2, Lhe;->d:LzF0;

    const/4 v3, 0x1

    iput-boolean v3, v2, Lhe;->c:Z

    goto :goto_1

    :cond_2
    new-instance v6, Lca;

    const/16 v1, 0x14

    invoke-direct {v6, p0, v1}, Lca;-><init>(Ljava/lang/Object;I)V

    iget-object v1, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v1, LXD0;

    invoke-static {v1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v7

    iget-object v1, p0, LXx2;->d:Ljava/lang/Object;

    move-object v8, v1

    check-cast v8, Ljava/util/LinkedHashMap;

    iget-object v1, p0, LXx2;->c:Ljava/lang/Object;

    move-object v5, v1

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v9

    new-instance v4, LTn2;

    invoke-direct/range {v4 .. v9}, LTn2;-><init>(Ljava/lang/String;Lca;Ljava/lang/Class;Ljava/util/LinkedHashMap;Ljava/util/List;)V

    return-object v4
.end method

.method public E()LGw2;
    .locals 10

    const/4 v0, 0x0

    const-string v1, "SELECT * FROM backupdata WHERE type=\'debugCounters\' ORDER BY timestamp DESC LIMIT 1"

    invoke-static {v0, v1}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v1

    iget-object v2, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v2, LuJ1;

    invoke-virtual {v2}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-static {v2, v1, v0}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v0

    :try_start_0
    const-string v2, "id"

    invoke-static {v0, v2}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v2

    const-string v3, "timestamp"

    invoke-static {v0, v3}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    const-string v4, "type"

    invoke-static {v0, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    const-string v5, "data"

    invoke-static {v0, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v6

    const/4 v7, 0x0

    if-eqz v6, :cond_2

    new-instance v6, LGw2;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    invoke-interface {v0, v2}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v8

    iput-wide v8, v6, LGw2;->a:J

    invoke-interface {v0, v3}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v2

    iput-wide v2, v6, LGw2;->b:J

    invoke-interface {v0, v4}, Landroid/database/Cursor;->isNull(I)Z

    move-result v2

    if-eqz v2, :cond_0

    iput-object v7, v6, LGw2;->c:Ljava/lang/String;

    goto :goto_0

    :catchall_0
    move-exception v2

    goto :goto_2

    :cond_0
    invoke-interface {v0, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v6, LGw2;->c:Ljava/lang/String;

    :goto_0
    invoke-interface {v0, v5}, Landroid/database/Cursor;->isNull(I)Z

    move-result v2

    if-eqz v2, :cond_1

    iput-object v7, v6, LGw2;->d:Ljava/lang/String;

    goto :goto_1

    :cond_1
    invoke-interface {v0, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v6, LGw2;->d:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    move-object v7, v6

    :cond_2
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    invoke-virtual {v1}, LwJ1;->release()V

    return-object v7

    :goto_2
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    invoke-virtual {v1}, LwJ1;->release()V

    throw v2
.end method

.method public G(LG;LcZ0;ZZLjava/lang/Boolean;Z)Ljava/util/List;
    .locals 8

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Lty2;

    iget-object v0, p0, LXx2;->f:Ljava/lang/Object;

    move-object v7, v0

    check-cast v7, Lo01;

    move-object v1, p1

    move v2, p3

    move v3, p4

    move-object v4, p5

    move v5, p6

    invoke-static/range {v1 .. v7}, Ls81;->O(LG;ZZLjava/lang/Boolean;ZLty2;Lo01;)LEF1;

    move-result-object p1

    if-nez p1, :cond_2

    instance-of p1, v1, LRu1;

    const/4 p3, 0x0

    if-eqz p1, :cond_1

    move-object p1, v1

    check-cast p1, LRu1;

    iget-object p1, p1, LG;->d:Ljava/lang/Object;

    check-cast p1, LIX1;

    instance-of p4, p1, LoI0;

    if-eqz p4, :cond_0

    check-cast p1, LoI0;

    goto :goto_0

    :cond_0
    move-object p1, p3

    :goto_0
    if-eqz p1, :cond_1

    iget-object p1, p1, LoI0;->a:LEF1;

    goto :goto_1

    :cond_1
    move-object p1, p3

    :cond_2
    :goto_1
    if-nez p1, :cond_3

    goto :goto_2

    :cond_3
    iget-object p3, p0, LXx2;->b:Ljava/lang/Object;

    check-cast p3, LsR0;

    invoke-virtual {p3, p1}, LsR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LVd;

    iget-object p1, p1, LVd;->a:Ljava/util/HashMap;

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-nez p1, :cond_4

    :goto_2
    sget-object p1, Ls00;->a:Ls00;

    :cond_4
    return-object p1
.end method

.method public I()V
    .locals 7

    iget-object v0, p0, LXx2;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ConcurrentLinkedQueue;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0x3e8

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    :cond_0
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/A2;

    if-eqz v3, :cond_1

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_2

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-lt v3, v2, :cond_0

    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, LXx2;->b:Ljava/lang/Object;

    check-cast v0, LjG0;

    new-instance v2, Lio/sentry/B2;

    invoke-direct {v2, v1}, Lio/sentry/B2;-><init>(Ljava/util/List;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v3, 0x0

    :try_start_0
    invoke-virtual {v0, v2}, LjG0;->q(Lio/sentry/B2;)Lio/sentry/internal/debugmeta/c;

    move-result-object v2

    const/4 v4, 0x0

    invoke-virtual {v0, v2, v4}, LjG0;->C(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    iget-object v0, v0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v4, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v5, "Capturing metrics failed."

    new-array v6, v3, [Ljava/lang/Object;

    invoke-interface {v0, v4, v2, v5, v6}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge v3, v0, :cond_3

    iget-object v0, p0, LXx2;->f:Ljava/lang/Object;

    check-cast v0, Lio/sentry/W1;

    iget-object v0, v0, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/transport/q;

    sget v2, Lio/sentry/transport/q;->a:I

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Ljava/util/concurrent/locks/AbstractQueuedSynchronizer;->releaseShared(I)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method

.method public J(Ljava/lang/String;)LSs;
    .locals 1

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LSs;

    return-object p1
.end method

.method public L(Ljava/lang/String;)LSs;
    .locals 6

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LSs;

    if-nez v1, :cond_4

    iget-object v1, p0, LXx2;->b:Ljava/lang/Object;

    check-cast v1, Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-nez v2, :cond_0

    move v5, v3

    goto :goto_0

    :cond_0
    add-int/lit8 v5, v2, -0x1

    invoke-virtual {v1, v5}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v5

    add-int/2addr v5, v4

    :goto_0
    if-gez v5, :cond_3

    :goto_1
    if-ge v3, v2, :cond_2

    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v5

    if-eq v3, v5, :cond_1

    goto :goto_2

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_2
    :goto_2
    move v5, v3

    :cond_3
    new-instance v2, LSs;

    sget-object v3, LEN;->c:LEN;

    invoke-direct {v2, v5, p1, v3}, LSs;-><init>(ILjava/lang/String;LEN;)V

    invoke-virtual {v0, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1, v5, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    iget-object p1, p0, LXx2;->d:Ljava/lang/Object;

    check-cast p1, Landroid/util/SparseBooleanArray;

    invoke-virtual {p1, v5, v4}, Landroid/util/SparseBooleanArray;->put(IZ)V

    iget-object p1, p0, LXx2;->e:Ljava/lang/Object;

    check-cast p1, LUs;

    invoke-interface {p1, v2}, LUs;->g(LSs;)V

    return-object v2

    :cond_4
    return-object v1
.end method

.method public N(ILandroid/content/Context;)Landroid/content/res/ColorStateList;
    .locals 8

    const v0, 0x7f080054

    if-ne p1, v0, :cond_0

    const p1, 0x7f060015

    invoke-static {p1, p2}, LeM;->I(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object p1

    return-object p1

    :cond_0
    const v0, 0x7f080082

    if-ne p1, v0, :cond_1

    const p1, 0x7f060018

    invoke-static {p1, p2}, LeM;->I(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object p1

    return-object p1

    :cond_1
    const v0, 0x7f080081

    const/4 v1, 0x0

    if-ne p1, v0, :cond_3

    const/4 p1, 0x3

    new-array v0, p1, [[I

    new-array p1, p1, [I

    const v2, 0x7f040164

    invoke-static {v2, p2}, LR92;->d(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object v3

    const/4 v4, 0x2

    const v5, 0x7f04012f

    const/4 v6, 0x1

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Landroid/content/res/ColorStateList;->isStateful()Z

    move-result v7

    if-eqz v7, :cond_2

    sget-object v2, LR92;->b:[I

    aput-object v2, v0, v1

    invoke-virtual {v3, v2, v1}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v2

    aput v2, p1, v1

    sget-object v1, LR92;->e:[I

    aput-object v1, v0, v6

    invoke-static {v5, p2}, LR92;->c(ILandroid/content/Context;)I

    move-result p2

    aput p2, p1, v6

    sget-object p2, LR92;->f:[I

    aput-object p2, v0, v4

    invoke-virtual {v3}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result p2

    aput p2, p1, v4

    goto :goto_0

    :cond_2
    sget-object v3, LR92;->b:[I

    aput-object v3, v0, v1

    invoke-static {v2, p2}, LR92;->b(ILandroid/content/Context;)I

    move-result v3

    aput v3, p1, v1

    sget-object v1, LR92;->e:[I

    aput-object v1, v0, v6

    invoke-static {v5, p2}, LR92;->c(ILandroid/content/Context;)I

    move-result v1

    aput v1, p1, v6

    sget-object v1, LR92;->f:[I

    aput-object v1, v0, v4

    invoke-static {v2, p2}, LR92;->c(ILandroid/content/Context;)I

    move-result p2

    aput p2, p1, v4

    :goto_0
    new-instance p2, Landroid/content/res/ColorStateList;

    invoke-direct {p2, v0, p1}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    return-object p2

    :cond_3
    const v0, 0x7f080048

    if-ne p1, v0, :cond_4

    const p1, 0x7f04012b

    invoke-static {p1, p2}, LR92;->c(ILandroid/content/Context;)I

    move-result p1

    invoke-static {p1, p2}, LXx2;->F(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object p1

    return-object p1

    :cond_4
    const v0, 0x7f080042

    if-ne p1, v0, :cond_5

    invoke-static {v1, p2}, LXx2;->F(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object p1

    return-object p1

    :cond_5
    const v0, 0x7f080047

    if-ne p1, v0, :cond_6

    const p1, 0x7f040129

    invoke-static {p1, p2}, LR92;->c(ILandroid/content/Context;)I

    move-result p1

    invoke-static {p1, p2}, LXx2;->F(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object p1

    return-object p1

    :cond_6
    const v0, 0x7f08007d

    if-eq p1, v0, :cond_c

    const v0, 0x7f08007e

    if-ne p1, v0, :cond_7

    goto :goto_1

    :cond_7
    iget-object v0, p0, LXx2;->b:Ljava/lang/Object;

    check-cast v0, [I

    invoke-static {p1, v0}, LXx2;->w(I[I)Z

    move-result v0

    if-eqz v0, :cond_8

    const p1, 0x7f040131

    invoke-static {p1, p2}, LR92;->d(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object p1

    return-object p1

    :cond_8
    iget-object v0, p0, LXx2;->e:Ljava/lang/Object;

    check-cast v0, [I

    invoke-static {p1, v0}, LXx2;->w(I[I)Z

    move-result v0

    if-eqz v0, :cond_9

    const p1, 0x7f060014

    invoke-static {p1, p2}, LeM;->I(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object p1

    return-object p1

    :cond_9
    iget-object v0, p0, LXx2;->f:Ljava/lang/Object;

    check-cast v0, [I

    invoke-static {p1, v0}, LXx2;->w(I[I)Z

    move-result v0

    if-eqz v0, :cond_a

    const p1, 0x7f060013

    invoke-static {p1, p2}, LeM;->I(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object p1

    return-object p1

    :cond_a
    const v0, 0x7f08007a

    if-ne p1, v0, :cond_b

    const p1, 0x7f060016

    invoke-static {p1, p2}, LeM;->I(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object p1

    return-object p1

    :cond_b
    const/4 p1, 0x0

    return-object p1

    :cond_c
    :goto_1
    const p1, 0x7f060017

    invoke-static {p1, p2}, LeM;->I(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object p1

    return-object p1
.end method

.method public O()Landroid/net/Uri;
    .locals 9

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v1, "mkdirs failed on "

    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    move-result-object v2

    iget-object v3, p0, LXx2;->d:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    if-nez v3, :cond_0

    const-string v3, "*/*"

    :cond_0
    invoke-virtual {v2, v3}, Landroid/webkit/MimeTypeMap;->getExtensionFromMimeType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, LXx2;->R()Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_5

    iget-object v3, p0, LXx2;->c:Ljava/lang/Object;

    check-cast v3, Landroid/net/Uri;

    invoke-virtual {v3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v3

    iget-object v5, p0, LXx2;->d:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    add-int/lit8 v5, v5, 0xd

    invoke-virtual {v3, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v3

    iget-object v5, p0, LXx2;->e:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    if-eqz v5, :cond_1

    goto :goto_0

    :cond_1
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v6

    invoke-virtual {v5, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v6, ""

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    :goto_0
    :try_start_0
    iget-object v6, p0, LXx2;->f:Ljava/lang/Object;

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v6

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_3

    :cond_2
    invoke-virtual {v0}, Landroid/content/Context;->getExternalCacheDir()Ljava/io/File;

    move-result-object v6

    :goto_1
    new-instance v7, Ljava/io/File;

    sget-object v8, Landroid/os/Environment;->DIRECTORY_DOWNLOADS:Ljava/lang/String;

    invoke-direct {v7, v6, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    move-result v6

    if-nez v6, :cond_4

    invoke-virtual {v7}, Ljava/io/File;->mkdirs()Z

    move-result v6

    if-eqz v6, :cond_3

    goto :goto_2

    :cond_3
    new-instance v0, Ljava/io/IOException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    :goto_2
    new-instance v1, Ljava/io/File;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "."

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v7, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    new-instance v2, Ljava/io/FileOutputStream;

    invoke-direct {v2, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    invoke-static {v2, v1}, Lio/sentry/config/a;->k(Ljava/io/FileOutputStream;Ljava/io/File;)Ljava/io/FileOutputStream;

    move-result-object v2

    const/4 v5, 0x0

    invoke-static {v3, v5}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/io/FileOutputStream;->write([B)V

    invoke-virtual {v2}, Ljava/io/OutputStream;->flush()V

    invoke-virtual {v2}, Ljava/io/FileOutputStream;->close()V

    invoke-static {v0, v1}, LPx1;->a(Lcom/facebook/react/bridge/ReactContext;Ljava/io/File;)Landroid/net/Uri;

    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    return-object v4

    :cond_5
    invoke-virtual {p0}, LXx2;->T()Z

    move-result v1

    if-eqz v1, :cond_7

    iget-object v1, p0, LXx2;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_6

    goto :goto_4

    :cond_6
    new-instance v2, Ljava/io/File;

    invoke-virtual {v1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v2}, LPx1;->a(Lcom/facebook/react/bridge/ReactContext;Ljava/io/File;)Landroid/net/Uri;

    move-result-object v0

    return-object v0

    :cond_7
    :goto_4
    return-object v4
.end method

.method public P(Landroid/content/Context;Lhg;Ljava/lang/Throwable;)Landroid/view/View;
    .locals 3

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, LXD0;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Couldn\'t create view of type "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "ExpoModulesCore"

    invoke-static {v2, v1, p3}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object p2, p2, Lhg;->j:Lv42;

    invoke-virtual {p2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LIz0;

    if-eqz p2, :cond_2

    instance-of v1, p3, Lexpo/modules/kotlin/exception/CodedException;

    if-eqz v1, :cond_0

    move-object v1, p3

    check-cast v1, Lexpo/modules/kotlin/exception/CodedException;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_1

    new-instance v1, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {v1, p3}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    :cond_1
    invoke-virtual {p2, v1}, LIz0;->d(Lexpo/modules/kotlin/exception/CodedException;)V

    :cond_2
    const-class p2, Landroid/view/ViewGroup;

    invoke-static {v0}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p2

    const-string p3, "context"

    if-eqz p2, :cond_3

    new-instance p2, LI10;

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p2, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    return-object p2

    :cond_3
    new-instance p2, LZ10;

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p2, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    return-object p2
.end method

.method public Q(J)V
    .locals 4

    iget-object v0, p0, LXx2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseArray;

    iget-object v1, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    iget-object v2, p0, LXx2;->e:Ljava/lang/Object;

    check-cast v2, LUs;

    invoke-interface {v2, p1, p2}, LUs;->n(J)V

    iget-object v3, p0, LXx2;->f:Ljava/lang/Object;

    check-cast v3, LUs;

    if-eqz v3, :cond_0

    invoke-interface {v3, p1, p2}, LUs;->n(J)V

    :cond_0
    invoke-interface {v2}, LUs;->h()Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, LXx2;->f:Ljava/lang/Object;

    check-cast p1, LUs;

    if-eqz p1, :cond_1

    invoke-interface {p1}, LUs;->h()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LXx2;->f:Ljava/lang/Object;

    check-cast p1, LUs;

    invoke-interface {p1, v1, v0}, LUs;->K(Ljava/util/HashMap;Landroid/util/SparseArray;)V

    invoke-interface {v2, v1}, LUs;->y(Ljava/util/HashMap;)V

    goto :goto_0

    :cond_1
    invoke-interface {v2, v1, v0}, LUs;->K(Ljava/util/HashMap;Landroid/util/SparseArray;)V

    :goto_0
    iget-object p1, p0, LXx2;->f:Ljava/lang/Object;

    check-cast p1, LUs;

    if-eqz p1, :cond_2

    invoke-interface {p1}, LUs;->delete()V

    const/4 p1, 0x0

    iput-object p1, p0, LXx2;->f:Ljava/lang/Object;

    :cond_2
    return-void
.end method

.method public R()Z
    .locals 6

    iget-object v0, p0, LXx2;->c:Ljava/lang/Object;

    check-cast v0, Landroid/net/Uri;

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v1

    const-string v3, "data"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x5

    invoke-virtual {v0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    move-result-object v0

    array-length v3, v0

    :goto_0
    if-ge v2, v3, :cond_1

    aget-char v4, v0, v2

    const/16 v5, 0x3b

    if-ne v4, v5, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LXx2;->d:Ljava/lang/Object;

    const/4 v0, 0x1

    return v0

    :cond_2
    return v2
.end method

.method public S(Lkx;)Z
    .locals 5

    invoke-virtual {p1}, Lkx;->e()Lkx;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Lkx;->f()Lo41;

    move-result-object v0

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    const-string v2, "Container"

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, Lty2;

    iget-object v2, p0, LXx2;->f:Ljava/lang/Object;

    check-cast v2, Lo01;

    invoke-static {v0, p1, v2}, LC90;->B(Lty2;Lkx;Lo01;)LEF1;

    move-result-object p1

    if-eqz p1, :cond_3

    sget-object v0, LeY1;->a:Ljava/util/LinkedHashSet;

    iget-object p1, p1, LEF1;->a:Ljava/lang/Class;

    const-string v0, "klass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Class;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    move-result-object p1

    invoke-static {p1}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object p1

    move v0, v1

    :cond_1
    :goto_0
    invoke-virtual {p1}, Li1;->hasNext()Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    invoke-virtual {p1}, Li1;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/annotation/Annotation;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2}, Ls81;->B(Ljava/lang/annotation/Annotation;)LXD0;

    move-result-object v2

    invoke-static {v2}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v2

    invoke-static {v2}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v2

    sget-object v4, LJC0;->b:Lkx;

    invoke-virtual {v2, v4}, Lkx;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    move v0, v3

    goto :goto_0

    :cond_2
    if-eqz v0, :cond_3

    return v3

    :cond_3
    :goto_1
    return v1
.end method

.method public T()Z
    .locals 5

    iget-object v0, p0, LXx2;->c:Ljava/lang/Object;

    check-cast v0, Landroid/net/Uri;

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_6

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v1

    const-string v2, "content"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v1

    const-string v2, "file"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    :cond_0
    iget-object v1, p0, LXx2;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/webkit/MimeTypeMap;->getFileExtensionFromUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    if-eqz v1, :cond_2

    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    move-result-object v4

    invoke-virtual {v4, v1}, Landroid/webkit/MimeTypeMap;->getMimeTypeFromExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_2
    move-object v1, v3

    :goto_0
    iput-object v1, p0, LXx2;->d:Ljava/lang/Object;

    if-nez v1, :cond_4

    iget-object v1, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object v4, p0, LXx2;->f:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Boolean;

    invoke-static {v1, v0, v4}, LPx1;->c(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/Boolean;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-static {v0}, Landroid/webkit/MimeTypeMap;->getFileExtensionFromUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/webkit/MimeTypeMap;->getMimeTypeFromExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :cond_3
    iput-object v3, p0, LXx2;->d:Ljava/lang/Object;

    :cond_4
    iget-object v0, p0, LXx2;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_5

    const-string v0, "*/*"

    iput-object v0, p0, LXx2;->d:Ljava/lang/Object;

    :cond_5
    :goto_1
    return v2

    :cond_6
    const/4 v0, 0x0

    return v0
.end method

.method public U(Lkx;LIX1;Ljava/util/List;)LOk;
    .locals 2

    const-string v0, "result"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LXx2;->c:Ljava/lang/Object;

    check-cast v0, Lt11;

    iget-object v1, p0, LXx2;->d:Ljava/lang/Object;

    check-cast v1, LTs;

    invoke-static {v0, p1, v1}, Lqh2;->K(Ls11;Lkx;LTs;)Ldx;

    move-result-object v0

    new-instance v1, LOk;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object p0, v1, LOk;->c:Ljava/lang/Object;

    iput-object v0, v1, LOk;->d:Ljava/lang/Object;

    iput-object p1, v1, LOk;->e:Ljava/lang/Object;

    iput-object p3, v1, LOk;->f:Ljava/lang/Object;

    iput-object p2, v1, LOk;->g:Ljava/lang/Object;

    iput-object p0, v1, LOk;->a:Ljava/lang/Object;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, v1, LOk;->b:Ljava/lang/Object;

    return-object v1
.end method

.method public V(Lkx;LbF1;Ljava/util/List;)LOk;
    .locals 1

    const-string v0, "result"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LeY1;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LXx2;->U(Lkx;LIX1;Ljava/util/List;)LOk;

    move-result-object p1

    return-object p1
.end method

.method public W(LG;Lsu1;ILtI0;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LT80;->B:LQ80;

    iget v1, p2, Lsu1;->d:I

    invoke-virtual {v0, v1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v5

    invoke-static {p2}, LFD0;->d(Lsu1;)Z

    move-result v6

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    move-object v7, v0

    check-cast v7, Lty2;

    iget-object v0, p0, LXx2;->f:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, Lo01;

    const/4 v3, 0x1

    const/4 v4, 0x1

    move-object v2, p1

    invoke-static/range {v2 .. v8}, Ls81;->O(LG;ZZLjava/lang/Boolean;ZLty2;Lo01;)LEF1;

    move-result-object p1

    const/4 v0, 0x0

    if-nez p1, :cond_2

    instance-of p1, v2, LRu1;

    if-eqz p1, :cond_1

    move-object p1, v2

    check-cast p1, LRu1;

    iget-object p1, p1, LG;->d:Ljava/lang/Object;

    check-cast p1, LIX1;

    instance-of v1, p1, LoI0;

    if-eqz v1, :cond_0

    check-cast p1, LoI0;

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-eqz p1, :cond_1

    iget-object p1, p1, LoI0;->a:LEF1;

    goto :goto_1

    :cond_1
    move-object p1, v0

    :cond_2
    :goto_1
    if-nez p1, :cond_3

    goto :goto_2

    :cond_3
    iget-object v1, p1, LEF1;->b:LjI0;

    iget-object v1, v1, LjI0;->b:Lo01;

    sget-object v3, LbS;->e:Lo01;

    const-string v4, "version"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v4, v3, LRn;->b:I

    iget v5, v3, LRn;->c:I

    iget v3, v3, LRn;->d:I

    invoke-virtual {v1, v4, v5, v3}, LRn;->a(III)Z

    move-result v1

    iget-object v3, v2, LG;->b:Ljava/lang/Object;

    check-cast v3, Lq41;

    iget-object v2, v2, LG;->c:Ljava/lang/Object;

    check-cast v2, LQU1;

    invoke-static {p2, v3, v2, p3, v1}, LXx2;->K(LD1;Lq41;LQU1;IZ)LcZ0;

    move-result-object p2

    if-nez p2, :cond_4

    goto :goto_2

    :cond_4
    iget-object p3, p0, LXx2;->b:Ljava/lang/Object;

    check-cast p3, LsR0;

    invoke-virtual {p3, p1}, LsR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p5, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_5

    :goto_2
    return-object v0

    :cond_5
    invoke-static {p4}, Lik2;->a(LtI0;)Z

    move-result p2

    if-eqz p2, :cond_9

    check-cast p1, LKD;

    instance-of p2, p1, Lws;

    if-eqz p2, :cond_6

    new-instance p2, LAh2;

    check-cast p1, Lws;

    iget-object p1, p1, LKD;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->byteValue()B

    move-result p1

    invoke-direct {p2, p1}, LAh2;-><init>(B)V

    return-object p2

    :cond_6
    instance-of p2, p1, LST1;

    if-eqz p2, :cond_7

    new-instance p2, LAh2;

    check-cast p1, LST1;

    iget-object p1, p1, LKD;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->shortValue()S

    move-result p1

    invoke-direct {p2, p1}, LAh2;-><init>(S)V

    return-object p2

    :cond_7
    instance-of p2, p1, LIx0;

    if-eqz p2, :cond_8

    new-instance p2, LAh2;

    check-cast p1, LIx0;

    iget-object p1, p1, LKD;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-direct {p2, p1}, LAh2;-><init>(I)V

    return-object p2

    :cond_8
    instance-of p2, p1, LTT0;

    if-eqz p2, :cond_9

    new-instance p2, LAh2;

    check-cast p1, LTT0;

    iget-object p1, p1, LKD;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide p3

    invoke-direct {p2, p3, p4}, LAh2;-><init>(J)V

    return-object p2

    :cond_9
    return-object p1
.end method

.method public X(LG;Lsu1;LJ;)Ljava/util/List;
    .locals 11

    iget-object v0, p1, LG;->c:Ljava/lang/Object;

    check-cast v0, LQU1;

    iget-object v1, p1, LG;->b:Ljava/lang/Object;

    check-cast v1, Lq41;

    sget-object v2, LT80;->B:LQ80;

    iget v3, p2, Lsu1;->d:I

    invoke-virtual {v2, v3}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v7

    invoke-static {p2}, LFD0;->d(Lsu1;)Z

    move-result v8

    sget-object v2, LJ;->a:LJ;

    if-ne p3, v2, :cond_1

    const/16 p3, 0x28

    invoke-static {p2, v1, v0, p3}, LR81;->F(Lsu1;Lq41;LQU1;I)LcZ0;

    move-result-object v6

    if-nez v6, :cond_0

    goto :goto_0

    :cond_0
    const/16 v9, 0x8

    move-object v4, p0

    move-object v5, p1

    invoke-static/range {v4 .. v9}, LXx2;->H(LXx2;LG;LcZ0;Ljava/lang/Boolean;ZI)Ljava/util/List;

    move-result-object p1

    return-object p1

    :cond_1
    move-object v5, p1

    const/16 p1, 0x30

    invoke-static {p2, v1, v0, p1}, LR81;->F(Lsu1;Lq41;LQU1;I)LcZ0;

    move-result-object v6

    if-nez v6, :cond_2

    goto :goto_0

    :cond_2
    iget-object p1, v6, LcZ0;->a:Ljava/lang/String;

    const-string p2, "$delegate"

    const/4 v0, 0x0

    invoke-static {p1, p2, v0}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    sget-object p2, LJ;->c:LJ;

    if-ne p3, p2, :cond_3

    const/4 v0, 0x1

    :cond_3
    if-eq p1, v0, :cond_4

    :goto_0
    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    :cond_4
    move-object v9, v7

    const/4 v7, 0x1

    move v10, v8

    const/4 v8, 0x1

    move-object v4, p0

    invoke-virtual/range {v4 .. v10}, LXx2;->G(LG;LcZ0;ZZLjava/lang/Boolean;Z)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public Y(Ljava/lang/String;)V
    .locals 5

    iget-object v0, p0, LXx2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseArray;

    iget-object v1, p0, LXx2;->d:Ljava/lang/Object;

    check-cast v1, Landroid/util/SparseBooleanArray;

    iget-object v2, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashMap;

    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LSs;

    if-eqz v3, :cond_1

    iget-object v4, v3, LSs;->c:Ljava/util/TreeSet;

    invoke-virtual {v4}, Ljava/util/TreeSet;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_1

    iget-object v4, v3, LSs;->d:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {v2, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget p1, v3, LSs;->a:I

    invoke-virtual {v1, p1}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v2

    iget-object v4, p0, LXx2;->e:Ljava/lang/Object;

    check-cast v4, LUs;

    invoke-interface {v4, v3, v2}, LUs;->A(LSs;Z)V

    if-eqz v2, :cond_0

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->remove(I)V

    invoke-virtual {v1, p1}, Landroid/util/SparseBooleanArray;->delete(I)V

    return-void

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    iget-object v0, p0, LXx2;->c:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseBooleanArray;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1}, Landroid/util/SparseBooleanArray;->put(IZ)V

    :cond_1
    return-void
.end method

.method public Z(Z)V
    .locals 6

    iget-object v0, p0, LXx2;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v1

    if-nez v1, :cond_1

    return-void

    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    move p1, v2

    goto :goto_1

    :cond_2
    const/16 p1, 0x1388

    :goto_1
    :try_start_0
    iget-object v1, p0, LXx2;->d:Ljava/lang/Object;

    check-cast v1, Lio/sentry/m2;

    new-instance v3, Lio/sentry/R0;

    const/16 v4, 0x9

    invoke-direct {v3, p0, v4}, Lio/sentry/R0;-><init>(Ljava/lang/Object;I)V

    int-to-long v4, p1

    invoke-virtual {v1, v4, v5, v3}, Lio/sentry/m2;->a(JLjava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v2, "Metrics batch processor flush task rejected"

    invoke-interface {v0, v1, v2, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public a(J)V
    .locals 3

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, LXx2;->Z(Z)V

    :try_start_0
    iget-object v1, p0, LXx2;->f:Ljava/lang/Object;

    check-cast v1, Lio/sentry/W1;

    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v1, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/transport/q;

    invoke-virtual {v2, p1, p2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide p1

    invoke-virtual {v1, v0, p1, p2}, Ljava/util/concurrent/locks/AbstractQueuedSynchronizer;->tryAcquireSharedNanos(IJ)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    iget-object p2, p0, LXx2;->a:Ljava/lang/Object;

    check-cast p2, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v1, "Failed to flush metrics events"

    invoke-interface {p2, v0, v1, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    return-void
.end method

.method public a0(Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 18

    move-object/from16 v1, p0

    iget-object v0, v1, LXx2;->f:Ljava/lang/Object;

    check-cast v0, LUo2;

    iget-object v0, v0, LUo2;->j:Ljava/lang/Boolean;

    iget-object v2, v1, LXx2;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v3, v1, LXx2;->a:Ljava/lang/Object;

    check-cast v3, Landroid/view/View;

    const-string v4, "snapshotContentContainer requested but ref is not a ScrollView (got "

    const/4 v5, 0x0

    :try_start_0
    invoke-virtual/range {p1 .. p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v6, :cond_0

    invoke-virtual/range {p1 .. p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    return-void

    :cond_0
    :try_start_1
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v6

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v7

    if-lez v6, :cond_13

    if-lez v7, :cond_13

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    if-eqz v9, :cond_1

    instance-of v9, v3, Landroid/widget/ScrollView;

    if-eqz v9, :cond_1

    move-object v9, v3

    check-cast v9, Landroid/widget/ScrollView;

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object v11, v5

    goto/16 :goto_c

    :cond_1
    move-object v9, v5

    :goto_0
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    if-nez v9, :cond_2

    sget-object v0, LUo2;->n:[B

    const-string v0, "Uo2"

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "); capturing the visible bounds instead."

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v4}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    const/4 v4, 0x0

    if-eqz v9, :cond_4

    move v0, v4

    move v10, v0

    :goto_1
    invoke-virtual {v9}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v11

    if-ge v0, v11, :cond_3

    invoke-virtual {v9, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v11

    invoke-virtual {v11}, Landroid/view/View;->getHeight()I

    move-result v11

    add-int/2addr v10, v11

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_3
    if-lez v10, :cond_4

    goto :goto_2

    :cond_4
    move v10, v7

    :goto_2
    iget-object v0, v1, LXx2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v11, Landroid/graphics/Point;

    invoke-direct {v11, v6, v10}, Landroid/graphics/Point;-><init>(II)V

    invoke-virtual {v0, v11}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    invoke-static {v6, v10}, LUo2;->e(II)Landroid/graphics/Bitmap;

    move-result-object v11
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    iget-object v0, v1, LXx2;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, v11}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    invoke-virtual {v2, v11}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    new-instance v0, Landroid/graphics/Canvas;

    invoke-direct {v0, v11}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    iget-object v12, v1, LXx2;->e:Ljava/lang/Object;

    check-cast v12, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v12, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    if-eqz v9, :cond_5

    invoke-virtual {v9}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v12

    goto :goto_3

    :catchall_1
    move-exception v0

    goto/16 :goto_c

    :cond_5
    move-object v12, v5

    :goto_3
    if-eqz v12, :cond_6

    iget v13, v12, Landroid/view/ViewGroup$LayoutParams;->width:I

    goto :goto_4

    :cond_6
    move v13, v4

    :goto_4
    if-eqz v12, :cond_7

    iget v14, v12, Landroid/view/ViewGroup$LayoutParams;->height:I

    goto :goto_5

    :cond_7
    move v14, v4

    :goto_5
    if-eqz v9, :cond_8

    invoke-virtual {v9}, Landroid/view/View;->getScrollX()I

    move-result v15

    goto :goto_6

    :cond_8
    move v15, v4

    :goto_6
    if-eqz v9, :cond_9

    invoke-virtual {v9}, Landroid/view/View;->getScrollY()I

    move-result v16
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    move/from16 v17, v16

    goto :goto_7

    :cond_9
    move/from16 v17, v4

    :goto_7
    if-eqz v9, :cond_b

    if-eqz v12, :cond_a

    :try_start_3
    iput v6, v12, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput v10, v12, Landroid/view/ViewGroup$LayoutParams;->height:I

    invoke-virtual {v9, v12}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_8

    :catchall_2
    move-exception v0

    move/from16 v3, v17

    goto :goto_a

    :cond_a
    :goto_8
    invoke-virtual {v9, v4, v4}, Landroid/widget/ScrollView;->scrollTo(II)V

    invoke-static {v9, v6, v10}, LUo2;->i(Landroid/widget/ScrollView;II)V

    :cond_b
    invoke-static {v3, v8}, LUo2;->l(Landroid/view/View;Ljava/util/ArrayList;)V

    invoke-virtual {v3, v0}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    invoke-virtual {v3, v4, v5}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    goto :goto_9

    :cond_c
    if-eqz v9, :cond_e

    if-eqz v12, :cond_d

    iput v13, v12, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput v14, v12, Landroid/view/ViewGroup$LayoutParams;->height:I

    invoke-virtual {v9, v12}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_d
    invoke-static {v9, v6, v7}, LUo2;->i(Landroid/widget/ScrollView;II)V

    move/from16 v3, v17

    invoke-virtual {v9, v15, v3}, Landroid/widget/ScrollView;->scrollTo(II)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :cond_e
    invoke-virtual/range {p1 .. p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_f

    if-eqz v11, :cond_f

    invoke-virtual {v2, v5}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Bitmap;

    if-eqz v0, :cond_f

    invoke-static {v0}, LUo2;->m(Landroid/graphics/Bitmap;)V

    :cond_f
    return-void

    :goto_a
    :try_start_5
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_b
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_10

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroid/view/View;

    invoke-virtual {v10, v4, v5}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    goto :goto_b

    :cond_10
    if-eqz v9, :cond_12

    if-eqz v12, :cond_11

    iput v13, v12, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput v14, v12, Landroid/view/ViewGroup$LayoutParams;->height:I

    invoke-virtual {v9, v12}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_11
    invoke-static {v9, v6, v7}, LUo2;->i(Landroid/widget/ScrollView;II)V

    invoke-virtual {v9, v15, v3}, Landroid/widget/ScrollView;->scrollTo(II)V

    :cond_12
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :cond_13
    :try_start_6
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v3, "Impossible to snapshot the view: view is invalid"

    invoke-direct {v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :goto_c
    invoke-virtual/range {p1 .. p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v3

    if-eqz v3, :cond_14

    if-eqz v11, :cond_14

    invoke-virtual {v2, v5}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/graphics/Bitmap;

    if-eqz v2, :cond_14

    invoke-static {v2}, LUo2;->m(Landroid/graphics/Bitmap;)V

    :cond_14
    throw v0
.end method

.method public b(Z)V
    .locals 3

    iget-object v0, p0, LXx2;->d:Ljava/lang/Object;

    check-cast v0, Lio/sentry/m2;

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, LXx2;->Z(Z)V

    new-instance p1, Lio/sentry/android/core/t;

    const/16 v1, 0xf

    invoke-direct {p1, p0, v1}, Lio/sentry/android/core/t;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, p1}, Lio/sentry/m2;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    return-void

    :cond_0
    iget-object p1, p0, LXx2;->a:Ljava/lang/Object;

    check-cast p1, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p1}, Lio/sentry/U2;->getShutdownTimeoutMillis()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lio/sentry/m2;->b(J)V

    :goto_0
    iget-object p1, p0, LXx2;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1

    invoke-virtual {p0}, LXx2;->I()V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public c(LG;Lfu1;)Ljava/util/List;
    .locals 8

    const-string v0, "container"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LG;->b:Ljava/lang/Object;

    check-cast v0, Lq41;

    iget p2, p2, Lfu1;->d:I

    invoke-interface {v0, p2}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p2

    move-object v0, p1

    check-cast v0, LRu1;

    iget-object v0, v0, LRu1;->g:Lkx;

    invoke-virtual {v0}, Lkx;->b()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lox;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "desc"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, LcZ0;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p2, 0x23

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {v4, p2}, LcZ0;-><init>(Ljava/lang/String;)V

    const/4 v6, 0x0

    const/16 v7, 0x3c

    const/4 v5, 0x0

    move-object v2, p0

    move-object v3, p1

    invoke-static/range {v2 .. v7}, LXx2;->H(LXx2;LG;LcZ0;Ljava/lang/Boolean;ZI)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public c0()V
    .locals 5

    iget-object v0, p0, LXx2;->e:Ljava/lang/Object;

    check-cast v0, LUs;

    iget-object v1, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    invoke-interface {v0, v1}, LUs;->k(Ljava/util/HashMap;)V

    iget-object v0, p0, LXx2;->c:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseBooleanArray;

    invoke-virtual {v0}, Landroid/util/SparseBooleanArray;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    iget-object v3, p0, LXx2;->b:Ljava/lang/Object;

    check-cast v3, Landroid/util/SparseArray;

    invoke-virtual {v0, v2}, Landroid/util/SparseBooleanArray;->keyAt(I)I

    move-result v4

    invoke-virtual {v3, v4}, Landroid/util/SparseArray;->remove(I)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroid/util/SparseBooleanArray;->clear()V

    iget-object v0, p0, LXx2;->d:Ljava/lang/Object;

    check-cast v0, Landroid/util/SparseBooleanArray;

    invoke-virtual {v0}, Landroid/util/SparseBooleanArray;->clear()V

    return-void
.end method

.method public d()Ljava/util/ArrayList;
    .locals 10

    const/4 v0, 0x0

    const-string v1, "SELECT * FROM backupdata"

    invoke-static {v0, v1}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v1

    iget-object v2, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v2, LuJ1;

    invoke-virtual {v2}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-static {v2, v1, v0}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v0

    :try_start_0
    const-string v2, "id"

    invoke-static {v0, v2}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v2

    const-string v3, "timestamp"

    invoke-static {v0, v3}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    const-string v4, "type"

    invoke-static {v0, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    const-string v5, "data"

    invoke-static {v0, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    new-instance v6, Ljava/util/ArrayList;

    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    move-result v7

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v7

    if-eqz v7, :cond_2

    new-instance v7, LGw2;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    invoke-interface {v0, v2}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v8

    iput-wide v8, v7, LGw2;->a:J

    invoke-interface {v0, v3}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v8

    iput-wide v8, v7, LGw2;->b:J

    invoke-interface {v0, v4}, Landroid/database/Cursor;->isNull(I)Z

    move-result v8

    const/4 v9, 0x0

    if-eqz v8, :cond_0

    iput-object v9, v7, LGw2;->c:Ljava/lang/String;

    goto :goto_1

    :catchall_0
    move-exception v2

    goto :goto_3

    :cond_0
    invoke-interface {v0, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v8

    iput-object v8, v7, LGw2;->c:Ljava/lang/String;

    :goto_1
    invoke-interface {v0, v5}, Landroid/database/Cursor;->isNull(I)Z

    move-result v8

    if-eqz v8, :cond_1

    iput-object v9, v7, LGw2;->d:Ljava/lang/String;

    goto :goto_2

    :cond_1
    invoke-interface {v0, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v8

    iput-object v8, v7, LGw2;->d:Ljava/lang/String;

    :goto_2
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_2
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    invoke-virtual {v1}, LwJ1;->release()V

    return-object v6

    :goto_3
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    invoke-virtual {v1}, LwJ1;->release()V

    throw v2
.end method

.method public f(LG;LD1;I)Ljava/util/List;
    .locals 9

    const-string v0, "proto"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kind"

    invoke-static {p3, v0}, LxM;->r(ILjava/lang/String;)V

    const/4 v0, 0x2

    if-ne p3, v0, :cond_0

    check-cast p2, Lsu1;

    sget-object p3, LJ;->a:LJ;

    invoke-virtual {p0, p1, p2, p3}, LXx2;->X(LG;Lsu1;LJ;)Ljava/util/List;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p1, LG;->b:Ljava/lang/Object;

    check-cast v0, Lq41;

    iget-object v1, p1, LG;->c:Ljava/lang/Object;

    check-cast v1, LQU1;

    const/4 v2, 0x0

    invoke-static {p2, v0, v1, p3, v2}, LXx2;->K(LD1;Lq41;LQU1;IZ)LcZ0;

    move-result-object v5

    if-nez v5, :cond_1

    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    :cond_1
    const/4 v7, 0x0

    const/16 v8, 0x3c

    const/4 v6, 0x0

    move-object v3, p0

    move-object v4, p1

    invoke-static/range {v3 .. v8}, LXx2;->H(LXx2;LG;LcZ0;Ljava/lang/Boolean;ZI)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public h(LCu1;Lq41;)Ljava/util/ArrayList;
    .locals 3

    const-string v0, "proto"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LED0;->f:LRf0;

    invoke-virtual {p1, v0}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object p1

    const-string v0, "getExtension(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p1, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LRt1;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, p0, LXx2;->e:Ljava/lang/Object;

    check-cast v2, LHw0;

    invoke-virtual {v2, v1, p2}, LHw0;->f(LRt1;Lq41;)LJd;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public i(Ljava/lang/Long;)Ljava/util/ArrayList;
    .locals 9

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, LuJ1;

    const/4 v1, 0x1

    const-string v2, "SELECT * FROM backupdata WHERE type=\'logPassive\' AND timestamp>? ORDER BY timestamp ASC"

    invoke-static {v1, v2}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v2

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    invoke-virtual {v2, v1, v3, v4}, LwJ1;->R(IJ)V

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 p1, 0x0

    invoke-static {v0, v2, p1}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    const-string v0, "id"

    invoke-static {p1, v0}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    const-string v1, "timestamp"

    invoke-static {p1, v1}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    const-string v3, "type"

    invoke-static {p1, v3}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    const-string v4, "data"

    invoke-static {p1, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    new-instance v5, Ljava/util/ArrayList;

    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    move-result v6

    if-eqz v6, :cond_2

    new-instance v6, LGw2;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v7

    iput-wide v7, v6, LGw2;->a:J

    invoke-interface {p1, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v7

    iput-wide v7, v6, LGw2;->b:J

    invoke-interface {p1, v3}, Landroid/database/Cursor;->isNull(I)Z

    move-result v7

    const/4 v8, 0x0

    if-eqz v7, :cond_0

    iput-object v8, v6, LGw2;->c:Ljava/lang/String;

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_0
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v7

    iput-object v7, v6, LGw2;->c:Ljava/lang/String;

    :goto_1
    invoke-interface {p1, v4}, Landroid/database/Cursor;->isNull(I)Z

    move-result v7

    if-eqz v7, :cond_1

    iput-object v8, v6, LGw2;->d:Ljava/lang/String;

    goto :goto_2

    :cond_1
    invoke-interface {p1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v7

    iput-object v7, v6, LGw2;->d:Ljava/lang/String;

    :goto_2
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_2
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v2}, LwJ1;->release()V

    return-object v5

    :goto_3
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v2}, LwJ1;->release()V

    throw v0
.end method

.method public j(Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 9

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, LuJ1;

    const/4 v1, 0x1

    const-string v2, "SELECT * FROM backupdata WHERE type=? ORDER BY timestamp ASC"

    invoke-static {v1, v2}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v2

    invoke-virtual {v2, v1, p1}, LwJ1;->J(ILjava/lang/String;)V

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 p1, 0x0

    invoke-static {v0, v2, p1}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    const-string v0, "id"

    invoke-static {p1, v0}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    const-string v1, "timestamp"

    invoke-static {p1, v1}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    const-string v3, "type"

    invoke-static {p1, v3}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    const-string v4, "data"

    invoke-static {p1, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    new-instance v5, Ljava/util/ArrayList;

    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    move-result v6

    if-eqz v6, :cond_2

    new-instance v6, LGw2;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v7

    iput-wide v7, v6, LGw2;->a:J

    invoke-interface {p1, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v7

    iput-wide v7, v6, LGw2;->b:J

    invoke-interface {p1, v3}, Landroid/database/Cursor;->isNull(I)Z

    move-result v7

    const/4 v8, 0x0

    if-eqz v7, :cond_0

    iput-object v8, v6, LGw2;->c:Ljava/lang/String;

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_0
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v7

    iput-object v7, v6, LGw2;->c:Ljava/lang/String;

    :goto_1
    invoke-interface {p1, v4}, Landroid/database/Cursor;->isNull(I)Z

    move-result v7

    if-eqz v7, :cond_1

    iput-object v8, v6, LGw2;->d:Ljava/lang/String;

    goto :goto_2

    :cond_1
    invoke-interface {p1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v7

    iput-object v7, v6, LGw2;->d:Ljava/lang/String;

    :goto_2
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_2
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v2}, LwJ1;->release()V

    return-object v5

    :goto_3
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v2}, LwJ1;->release()V

    throw v0
.end method

.method public k(LHu1;Lq41;)Ljava/util/ArrayList;
    .locals 3

    const-string v0, "proto"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LED0;->h:LRf0;

    invoke-virtual {p1, v0}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object p1

    const-string v0, "getExtension(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p1, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LRt1;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, p0, LXx2;->e:Ljava/lang/Object;

    check-cast v2, LHw0;

    invoke-virtual {v2, v1, p2}, LHw0;->f(LRt1;Lq41;)LJd;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public l(J)V
    .locals 4

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, LuJ1;

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    iget-object v1, p0, LXx2;->e:Ljava/lang/Object;

    check-cast v1, LK42;

    invoke-virtual {v1}, LG;->a()LA32;

    move-result-object v2

    const/4 v3, 0x1

    invoke-interface {v2, v3, p1, p2}, Ly32;->R(IJ)V

    invoke-virtual {v0}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v2}, LA32;->n()I

    invoke-virtual {v0}, LuJ1;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, LuJ1;->endTransaction()V

    invoke-virtual {v1, v2}, LG;->l(LA32;)V

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {v0}, LuJ1;->endTransaction()V

    invoke-virtual {v1, v2}, LG;->l(LA32;)V

    throw p1
.end method

.method public m(LG;LD1;IILKu1;)Ljava/util/List;
    .locals 9

    const-string p5, "callableProto"

    invoke-static {p2, p5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p5, "kind"

    invoke-static {p3, p5}, LxM;->r(ILjava/lang/String;)V

    iget-object p5, p1, LG;->b:Ljava/lang/Object;

    check-cast p5, Lq41;

    iget-object v0, p1, LG;->c:Ljava/lang/Object;

    check-cast v0, LQU1;

    const/4 v1, 0x0

    invoke-static {p2, p5, v0, p3, v1}, LXx2;->K(LD1;Lq41;LQU1;IZ)LcZ0;

    move-result-object p3

    if-eqz p3, :cond_7

    instance-of p5, p2, Lku1;

    const/16 v0, 0x20

    const/16 v2, 0x40

    const/4 v3, 0x1

    if-eqz p5, :cond_1

    check-cast p2, Lku1;

    iget p2, p2, Lku1;->c:I

    and-int/lit8 p5, p2, 0x20

    if-ne p5, v0, :cond_0

    goto :goto_0

    :cond_0
    and-int/2addr p2, v2

    if-ne p2, v2, :cond_5

    :goto_0
    move v1, v3

    goto :goto_2

    :cond_1
    instance-of p5, p2, Lsu1;

    if-eqz p5, :cond_3

    check-cast p2, Lsu1;

    iget p2, p2, Lsu1;->c:I

    and-int/lit8 p5, p2, 0x20

    if-ne p5, v0, :cond_2

    goto :goto_1

    :cond_2
    and-int/2addr p2, v2

    if-ne p2, v2, :cond_5

    :goto_1
    goto :goto_0

    :cond_3
    instance-of p5, p2, LXt1;

    if-eqz p5, :cond_6

    move-object p2, p1

    check-cast p2, LRu1;

    iget-object p5, p2, LRu1;->h:LTt1;

    sget-object v0, LTt1;->d:LTt1;

    if-ne p5, v0, :cond_4

    const/4 v1, 0x2

    goto :goto_2

    :cond_4
    iget-boolean p2, p2, LRu1;->i:Z

    if-eqz p2, :cond_5

    goto :goto_0

    :cond_5
    :goto_2
    add-int/2addr p4, v1

    new-instance v5, LcZ0;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p3, p3, LcZ0;->a:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {v5, p2}, LcZ0;-><init>(Ljava/lang/String;)V

    const/4 v7, 0x0

    const/16 v8, 0x3c

    const/4 v6, 0x0

    move-object v3, p0

    move-object v4, p1

    invoke-static/range {v3 .. v8}, LXx2;->H(LXx2;LG;LcZ0;Ljava/lang/Boolean;ZI)Ljava/util/List;

    move-result-object p1

    return-object p1

    :cond_6
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "Unsupported message: "

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method

.method public varargs n([LGw2;)V
    .locals 2

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, LuJ1;

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual {v0}, LuJ1;->beginTransaction()V

    :try_start_0
    iget-object v1, p0, LXx2;->b:Ljava/lang/Object;

    check-cast v1, LiR;

    invoke-virtual {v1, p1}, Lp10;->s([Ljava/lang/Object;)V

    invoke-virtual {v0}, LuJ1;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, LuJ1;->endTransaction()V

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {v0}, LuJ1;->endTransaction()V

    throw p1
.end method

.method public p(LRu1;)Ljava/util/ArrayList;
    .locals 5

    const-string v0, "container"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LG;->d:Ljava/lang/Object;

    check-cast v0, LIX1;

    instance-of v1, v0, LoI0;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, LoI0;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    iget-object v2, v0, LoI0;->a:LEF1;

    :cond_1
    if-eqz v2, :cond_4

    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v0, v2, LEF1;->a:Ljava/lang/Class;

    const-string v1, "klass"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    move-result-object v0

    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v0

    :cond_2
    :goto_1
    invoke-virtual {v0}, Li1;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual {v0}, Li1;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/annotation/Annotation;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v1}, Ls81;->B(Ljava/lang/annotation/Annotation;)LXD0;

    move-result-object v2

    invoke-static {v2}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v2

    invoke-static {v2}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v3

    new-instance v4, LbF1;

    invoke-direct {v4, v1}, LbF1;-><init>(Ljava/lang/annotation/Annotation;)V

    invoke-virtual {p0, v3, v4, p1}, LXx2;->V(Lkx;LbF1;Ljava/util/List;)LOk;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-static {v3, v1, v2}, Lgw2;->N(LlI0;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V

    goto :goto_1

    :cond_3
    return-object p1

    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Class for loading annotations is not found: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, LRu1;->g:Lkx;

    invoke-virtual {p1}, Lkx;->a()LRc0;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public q(LG;Lsu1;LtI0;)Ljava/lang/Object;
    .locals 7

    const-string v0, "proto"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v4, 0x2

    sget-object v6, LI;->c:LI;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v5, p3

    invoke-virtual/range {v1 .. v6}, LXx2;->W(LG;Lsu1;ILtI0;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public s(LG;Lsu1;)Ljava/util/List;
    .locals 1

    const-string v0, "proto"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LJ;->b:LJ;

    invoke-virtual {p0, p1, p2, v0}, LXx2;->X(LG;Lsu1;LJ;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public t(LG;Lsu1;)Ljava/util/List;
    .locals 1

    const-string v0, "proto"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LJ;->c:LJ;

    invoke-virtual {p0, p1, p2, v0}, LXx2;->X(LG;Lsu1;LJ;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public v(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, LXx2;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Property \"autoMetadata\" has not been set"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public x(LG;Lsu1;LtI0;)Ljava/lang/Object;
    .locals 7

    const-string v0, "proto"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v4, 0x3

    sget-object v6, LI;->b:LI;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v5, p3

    invoke-virtual/range {v1 .. v6}, LXx2;->W(LG;Lsu1;ILtI0;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public y(LG;LD1;I)Ljava/util/List;
    .locals 6

    const-string v0, "proto"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kind"

    invoke-static {p3, v0}, LxM;->r(ILjava/lang/String;)V

    iget-object v0, p1, LG;->b:Ljava/lang/Object;

    check-cast v0, Lq41;

    iget-object v1, p1, LG;->c:Ljava/lang/Object;

    check-cast v1, LQU1;

    const/4 v2, 0x0

    invoke-static {p2, v0, v1, p3, v2}, LXx2;->K(LD1;Lq41;LQU1;IZ)LcZ0;

    move-result-object p2

    if-eqz p2, :cond_0

    new-instance v2, LcZ0;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p2, p2, LcZ0;->a:Ljava/lang/String;

    const-string v0, "@0"

    invoke-static {p2, v0, p3}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {v2, p2}, LcZ0;-><init>(Ljava/lang/String;)V

    const/4 v4, 0x0

    const/16 v5, 0x3c

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-static/range {v0 .. v5}, LXx2;->H(LXx2;LG;LcZ0;Ljava/lang/Boolean;ZI)Ljava/util/List;

    move-result-object p1

    return-object p1

    :cond_0
    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method

.method public z()V
    .locals 4

    iget-object v0, p0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, LuJ1;

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    iget-object v1, p0, LXx2;->f:Ljava/lang/Object;

    check-cast v1, LK42;

    invoke-virtual {v1}, LG;->a()LA32;

    move-result-object v2

    invoke-virtual {v0}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v2}, LA32;->n()I

    invoke-virtual {v0}, LuJ1;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, LuJ1;->endTransaction()V

    invoke-virtual {v1, v2}, LG;->l(LA32;)V

    return-void

    :catchall_0
    move-exception v3

    invoke-virtual {v0}, LuJ1;->endTransaction()V

    invoke-virtual {v1, v2}, LG;->l(LA32;)V

    throw v3
.end method
