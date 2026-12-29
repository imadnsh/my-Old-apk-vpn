.class public final Ll02;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:LDS1;

.field public c:[[I

.field public d:[LDS1;

.field public e:Lk02;

.field public f:Lk02;

.field public g:Lk02;

.field public h:Lk02;


# direct methods
.method public constructor <init>(LDS1;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0}, Ll02;->b()V

    sget-object v0, Landroid/util/StateSet;->WILD_CARD:[I

    invoke-virtual {p0, v0, p1}, Ll02;->a([ILDS1;)V

    return-void
.end method


# virtual methods
.method public final a([ILDS1;)V
    .locals 5

    iget v0, p0, Ll02;->a:I

    if-eqz v0, :cond_0

    array-length v1, p1

    if-nez v1, :cond_1

    :cond_0
    iput-object p2, p0, Ll02;->b:LDS1;

    :cond_1
    iget-object v1, p0, Ll02;->c:[[I

    array-length v2, v1

    if-lt v0, v2, :cond_2

    add-int/lit8 v2, v0, 0xa

    new-array v3, v2, [[I

    const/4 v4, 0x0

    invoke-static {v1, v4, v3, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput-object v3, p0, Ll02;->c:[[I

    new-array v1, v2, [LDS1;

    iget-object v2, p0, Ll02;->d:[LDS1;

    invoke-static {v2, v4, v1, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput-object v1, p0, Ll02;->d:[LDS1;

    :cond_2
    iget-object v0, p0, Ll02;->c:[[I

    iget v1, p0, Ll02;->a:I

    aput-object p1, v0, v1

    iget-object p1, p0, Ll02;->d:[LDS1;

    aput-object p2, p1, v1

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Ll02;->a:I

    return-void
.end method

.method public final b()V
    .locals 2

    new-instance v0, LDS1;

    invoke-direct {v0}, LDS1;-><init>()V

    iput-object v0, p0, Ll02;->b:LDS1;

    const/16 v0, 0xa

    new-array v1, v0, [[I

    iput-object v1, p0, Ll02;->c:[[I

    new-array v0, v0, [LDS1;

    iput-object v0, p0, Ll02;->d:[LDS1;

    return-void
.end method
