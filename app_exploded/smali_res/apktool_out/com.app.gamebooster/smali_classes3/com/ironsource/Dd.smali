.class public Lcom/ironsource/Dd;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/Dd$a;
    }
.end annotation


# instance fields
.field private a:Z

.field private b:Z

.field private c:Z

.field private d:Lcom/ironsource/Hd;

.field private e:I

.field private f:I


# direct methods
.method private constructor <init>(ZZZLcom/ironsource/Hd;II)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Lcom/ironsource/Dd;->a:Z

    .line 4
    iput-boolean p2, p0, Lcom/ironsource/Dd;->b:Z

    .line 5
    iput-boolean p3, p0, Lcom/ironsource/Dd;->c:Z

    .line 6
    iput-object p4, p0, Lcom/ironsource/Dd;->d:Lcom/ironsource/Hd;

    .line 7
    iput p5, p0, Lcom/ironsource/Dd;->e:I

    .line 8
    iput p6, p0, Lcom/ironsource/Dd;->f:I

    return-void
.end method

.method public synthetic constructor <init>(ZZZLcom/ironsource/Hd;III)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/ironsource/Dd;-><init>(ZZZLcom/ironsource/Hd;II)V

    return-void
.end method


# virtual methods
.method public a()Lcom/ironsource/Hd;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Dd;->d:Lcom/ironsource/Hd;

    return-object v0
.end method

.method public b()I
    .locals 1

    iget v0, p0, Lcom/ironsource/Dd;->e:I

    return v0
.end method

.method public c()I
    .locals 1

    iget v0, p0, Lcom/ironsource/Dd;->f:I

    return v0
.end method

.method public d()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ironsource/Dd;->b:Z

    return v0
.end method

.method public e()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ironsource/Dd;->a:Z

    return v0
.end method

.method public f()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ironsource/Dd;->c:Z

    return v0
.end method
