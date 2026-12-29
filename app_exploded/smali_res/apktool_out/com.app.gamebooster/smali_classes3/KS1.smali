.class public final LKS1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYE;


# instance fields
.field public final a:Z

.field public final b:Landroid/graphics/Path$FillType;

.field public final c:Ljava/lang/String;

.field public final d:LNb;

.field public final e:LNb;

.field public final f:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLandroid/graphics/Path$FillType;LNb;LNb;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKS1;->c:Ljava/lang/String;

    iput-boolean p2, p0, LKS1;->a:Z

    iput-object p3, p0, LKS1;->b:Landroid/graphics/Path$FillType;

    iput-object p4, p0, LKS1;->d:LNb;

    iput-object p5, p0, LKS1;->e:LNb;

    iput-boolean p6, p0, LKS1;->f:Z

    return-void
.end method


# virtual methods
.method public final a(LIU0;LuU0;Lym;)LEE;
    .locals 0

    new-instance p2, LH70;

    invoke-direct {p2, p1, p3, p0}, LH70;-><init>(LIU0;Lym;LKS1;)V

    return-object p2
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ShapeFill{color=, fillEnabled="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v1, p0, LKS1;->a:Z

    const/16 v2, 0x7d

    invoke-static {v0, v1, v2}, LGD0;->n(Ljava/lang/StringBuilder;ZC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
