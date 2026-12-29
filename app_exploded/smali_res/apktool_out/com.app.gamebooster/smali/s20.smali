.class public final Ls20;
.super Lu20;
.source "SourceFile"


# instance fields
.field public final c:Lnu;

.field public final synthetic d:Lw20;


# direct methods
.method public constructor <init>(Lw20;JLnu;)V
    .locals 0

    iput-object p1, p0, Ls20;->d:Lw20;

    invoke-direct {p0, p2, p3}, Lu20;-><init>(J)V

    iput-object p4, p0, Ls20;->c:Lnu;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Ls20;->c:Lnu;

    iget-object v1, p0, Ls20;->d:Lw20;

    invoke-virtual {v0, v1}, Lnu;->C(LKG;)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-super {p0}, Lu20;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ls20;->c:Lnu;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
