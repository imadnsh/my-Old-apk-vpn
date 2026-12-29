.class public Lcom/ironsource/S1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Lcom/ironsource/g2;

.field private b:Lcom/ironsource/mf;

.field private c:Lcom/ironsource/Fg;

.field private d:Z

.field private e:Lcom/ironsource/W1;

.field private f:Lcom/ironsource/c2;

.field private g:Lcom/ironsource/b2;

.field private h:Lcom/ironsource/Ad;

.field private i:Lcom/ironsource/Q1;

.field private j:Ljava/lang/String;

.field private k:Lcom/ironsource/Z1;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lcom/ironsource/g2;

    invoke-direct {v0}, Lcom/ironsource/g2;-><init>()V

    iput-object v0, p0, Lcom/ironsource/S1;->a:Lcom/ironsource/g2;

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/g2;Lcom/ironsource/mf;Lcom/ironsource/Fg;ZLcom/ironsource/W1;Lcom/ironsource/c2;Lcom/ironsource/b2;Lcom/ironsource/Ad;Lcom/ironsource/Q1;Ljava/lang/String;Lcom/ironsource/Z1;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/ironsource/S1;->a:Lcom/ironsource/g2;

    .line 5
    iput-object p2, p0, Lcom/ironsource/S1;->b:Lcom/ironsource/mf;

    .line 6
    iput-object p3, p0, Lcom/ironsource/S1;->c:Lcom/ironsource/Fg;

    .line 7
    iput-boolean p4, p0, Lcom/ironsource/S1;->d:Z

    .line 8
    iput-object p5, p0, Lcom/ironsource/S1;->e:Lcom/ironsource/W1;

    .line 9
    iput-object p6, p0, Lcom/ironsource/S1;->f:Lcom/ironsource/c2;

    .line 10
    iput-object p7, p0, Lcom/ironsource/S1;->g:Lcom/ironsource/b2;

    .line 11
    iput-object p8, p0, Lcom/ironsource/S1;->h:Lcom/ironsource/Ad;

    .line 12
    iput-object p9, p0, Lcom/ironsource/S1;->i:Lcom/ironsource/Q1;

    .line 13
    iput-object p10, p0, Lcom/ironsource/S1;->j:Ljava/lang/String;

    .line 14
    iput-object p11, p0, Lcom/ironsource/S1;->k:Lcom/ironsource/Z1;

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/S1;->j:Ljava/lang/String;

    return-object v0
.end method

.method public b()Lcom/ironsource/Z1;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/S1;->k:Lcom/ironsource/Z1;

    return-object v0
.end method

.method public c()Lcom/ironsource/Q1;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/S1;->i:Lcom/ironsource/Q1;

    return-object v0
.end method

.method public d()Lcom/ironsource/W1;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/S1;->e:Lcom/ironsource/W1;

    return-object v0
.end method

.method public e()Lcom/ironsource/b2;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/S1;->g:Lcom/ironsource/b2;

    return-object v0
.end method

.method public f()Lcom/ironsource/c2;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/S1;->f:Lcom/ironsource/c2;

    return-object v0
.end method

.method public g()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ironsource/S1;->d:Z

    return v0
.end method

.method public h()Lcom/ironsource/g2;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/S1;->a:Lcom/ironsource/g2;

    return-object v0
.end method

.method public i()Lcom/ironsource/Ad;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/S1;->h:Lcom/ironsource/Ad;

    return-object v0
.end method

.method public j()Lcom/ironsource/mf;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/S1;->b:Lcom/ironsource/mf;

    return-object v0
.end method

.method public k()Lcom/ironsource/Fg;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/S1;->c:Lcom/ironsource/Fg;

    return-object v0
.end method
