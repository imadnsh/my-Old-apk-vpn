.class public final Lo7;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:Lo7;

.field public static final d:Lo7;

.field public static final e:Lo7;

.field public static final f:Lo7;

.field public static final g:Lo7;


# instance fields
.field public final a:I

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lo7;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1}, Lo7;-><init>(II)V

    sput-object v0, Lo7;->c:Lo7;

    new-instance v0, Lo7;

    const/4 v2, 0x1

    invoke-direct {v0, v2, v1}, Lo7;-><init>(II)V

    sput-object v0, Lo7;->d:Lo7;

    new-instance v0, Lo7;

    const/4 v3, 0x2

    invoke-direct {v0, v3, v1}, Lo7;-><init>(II)V

    sput-object v0, Lo7;->e:Lo7;

    new-instance v0, Lo7;

    invoke-direct {v0, v2, v2}, Lo7;-><init>(II)V

    sput-object v0, Lo7;->f:Lo7;

    new-instance v0, Lo7;

    invoke-direct {v0, v2, v3}, Lo7;-><init>(II)V

    sput-object v0, Lo7;->g:Lo7;

    return-void
.end method

.method public constructor <init>(II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lo7;->a:I

    iput p2, p0, Lo7;->b:I

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    const-class v2, Lo7;

    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_2

    return v2

    :cond_2
    const-string v1, "null cannot be cast to non-null type androidx.glance.layout.Alignment"

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lo7;

    iget v1, p0, Lo7;->a:I

    iget v3, p1, Lo7;->a:I

    if-ne v1, v3, :cond_3

    iget v1, p0, Lo7;->b:I

    iget p1, p1, Lo7;->b:I

    if-ne v1, p1, :cond_3

    return v0

    :cond_3
    return v2
.end method

.method public final hashCode()I
    .locals 2

    iget v0, p0, Lo7;->a:I

    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lo7;->b:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Alignment(horizontal="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lo7;->a:I

    invoke-static {v1}, Lk7;->b(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", vertical="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lo7;->b:I

    invoke-static {v1}, Lm7;->b(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
