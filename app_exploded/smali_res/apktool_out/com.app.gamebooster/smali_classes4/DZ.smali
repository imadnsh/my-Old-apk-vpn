.class public final LDZ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LzZ;


# instance fields
.field public a:Lfh0;

.field public b:LCr0;

.field public c:LWb2;

.field public d:I


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ldh0;->a:Ldh0;

    iput-object v0, p0, LDZ;->a:Lfh0;

    const/4 v0, 0x1

    iput v0, p0, LDZ;->d:I

    return-void
.end method


# virtual methods
.method public final a(Lfh0;)V
    .locals 0

    iput-object p1, p0, LDZ;->a:Lfh0;

    return-void
.end method

.method public final b()Lfh0;
    .locals 1

    iget-object v0, p0, LDZ;->a:Lfh0;

    return-object v0
.end method

.method public final copy()LzZ;
    .locals 2

    new-instance v0, LDZ;

    invoke-direct {v0}, LDZ;-><init>()V

    iget-object v1, p0, LDZ;->a:Lfh0;

    iput-object v1, v0, LDZ;->a:Lfh0;

    iget-object v1, p0, LDZ;->b:LCr0;

    iput-object v1, v0, LDZ;->b:LCr0;

    iget-object v1, p0, LDZ;->c:LWb2;

    iput-object v1, v0, LDZ;->c:LWb2;

    iget v1, p0, LDZ;->d:I

    iput v1, v0, LDZ;->d:I

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "EmittableImage(modifier="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LDZ;->a:Lfh0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", provider="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LDZ;->b:LCr0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", colorFilterParams="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LDZ;->c:LWb2;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", contentScale="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LDZ;->d:I

    invoke-static {v1}, LbF;->a(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
