.class public final LHZ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LzZ;


# instance fields
.field public a:Ljava/lang/String;

.field public b:LE92;

.field public c:I

.field public d:Lfh0;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, ""

    iput-object v0, p0, LHZ;->a:Ljava/lang/String;

    const v0, 0x7fffffff

    iput v0, p0, LHZ;->c:I

    sget-object v0, Ldh0;->a:Ldh0;

    iput-object v0, p0, LHZ;->d:Lfh0;

    return-void
.end method


# virtual methods
.method public final a(Lfh0;)V
    .locals 0

    iput-object p1, p0, LHZ;->d:Lfh0;

    return-void
.end method

.method public final b()Lfh0;
    .locals 1

    iget-object v0, p0, LHZ;->d:Lfh0;

    return-object v0
.end method

.method public final copy()LzZ;
    .locals 2

    new-instance v0, LHZ;

    invoke-direct {v0}, LHZ;-><init>()V

    iget-object v1, p0, LHZ;->d:Lfh0;

    iput-object v1, v0, LHZ;->d:Lfh0;

    iget-object v1, p0, LHZ;->a:Ljava/lang/String;

    iput-object v1, v0, LHZ;->a:Ljava/lang/String;

    iget-object v1, p0, LHZ;->b:LE92;

    iput-object v1, v0, LHZ;->b:LE92;

    iget v1, p0, LHZ;->c:I

    iput v1, v0, LHZ;->c:I

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "EmittableText("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LHZ;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", style="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LHZ;->b:LE92;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", modifier="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LHZ;->d:Lfh0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", maxLines="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LHZ;->c:I

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, Lvk;->o(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
