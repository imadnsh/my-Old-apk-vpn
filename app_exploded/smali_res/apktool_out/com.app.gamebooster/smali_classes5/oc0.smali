.class public final Loc0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# static fields
.field public static final b:Loc0;

.field public static final c:Loc0;

.field public static final d:Loc0;

.field public static final e:Loc0;

.field public static final f:Loc0;

.field public static final g:Loc0;

.field public static final h:Ljava/util/List;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    new-instance v0, Loc0;

    const/16 v1, 0x64

    invoke-direct {v0, v1}, Loc0;-><init>(I)V

    new-instance v1, Loc0;

    const/16 v2, 0xc8

    invoke-direct {v1, v2}, Loc0;-><init>(I)V

    new-instance v2, Loc0;

    const/16 v3, 0x12c

    invoke-direct {v2, v3}, Loc0;-><init>(I)V

    new-instance v3, Loc0;

    const/16 v4, 0x190

    invoke-direct {v3, v4}, Loc0;-><init>(I)V

    sput-object v3, Loc0;->b:Loc0;

    new-instance v4, Loc0;

    const/16 v5, 0x1f4

    invoke-direct {v4, v5}, Loc0;-><init>(I)V

    sput-object v4, Loc0;->c:Loc0;

    new-instance v5, Loc0;

    const/16 v6, 0x258

    invoke-direct {v5, v6}, Loc0;-><init>(I)V

    sput-object v5, Loc0;->d:Loc0;

    new-instance v6, Loc0;

    const/16 v7, 0x2bc

    invoke-direct {v6, v7}, Loc0;-><init>(I)V

    new-instance v7, Loc0;

    const/16 v8, 0x320

    invoke-direct {v7, v8}, Loc0;-><init>(I)V

    new-instance v8, Loc0;

    const/16 v9, 0x384

    invoke-direct {v8, v9}, Loc0;-><init>(I)V

    sput-object v3, Loc0;->e:Loc0;

    sput-object v4, Loc0;->f:Loc0;

    sput-object v6, Loc0;->g:Loc0;

    filled-new-array/range {v0 .. v8}, [Loc0;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Loc0;->h:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Loc0;->a:I

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-gt v1, p1, :cond_0

    const/16 v2, 0x3e9

    if-ge p1, v2, :cond_0

    move v0, v1

    :cond_0
    if-nez v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Font weight can be in range [1, 1000]. Current value: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ltw0;->a(Ljava/lang/String;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public final a(Loc0;)I
    .locals 1

    iget v0, p0, Loc0;->a:I

    iget p1, p1, Loc0;->a:I

    invoke-static {v0, p1}, Lbz0;->u(II)I

    move-result p1

    return p1
.end method

.method public final bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    check-cast p1, Loc0;

    invoke-virtual {p0, p1}, Loc0;->a(Loc0;)I

    move-result p1

    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Loc0;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Loc0;

    iget p1, p1, Loc0;->a:I

    iget v1, p0, Loc0;->a:I

    if-eq v1, p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final hashCode()I
    .locals 1

    iget v0, p0, Loc0;->a:I

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "FontWeight(weight="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Loc0;->a:I

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, Lvk;->o(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
