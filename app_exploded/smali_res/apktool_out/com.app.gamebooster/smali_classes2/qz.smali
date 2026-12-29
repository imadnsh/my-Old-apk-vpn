.class public abstract Lqz;
.super Lm0;
.source "SourceFile"


# instance fields
.field public final a:LyF0;


# direct methods
.method public constructor <init>(LyF0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lqz;->a:LyF0;

    return-void
.end method


# virtual methods
.method public f(LkC;ILjava/lang/Object;)V
    .locals 3

    invoke-interface {p0}, LyF0;->getDescriptor()LAQ1;

    move-result-object v0

    iget-object v1, p0, Lqz;->a:LyF0;

    const/4 v2, 0x0

    invoke-interface {p1, v0, p2, v1, v2}, LkC;->z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p2, p3, p1}, Lqz;->i(ILjava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method

.method public abstract i(ILjava/lang/Object;Ljava/lang/Object;)V
.end method

.method public serialize(LI00;Ljava/lang/Object;)V
    .locals 6

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p2}, Lm0;->d(Ljava/lang/Object;)I

    move-result v0

    invoke-interface {p0}, LyF0;->getDescriptor()LAQ1;

    move-result-object v1

    invoke-interface {p1, v1, v0}, LI00;->t(LAQ1;I)LlC;

    move-result-object p1

    invoke-virtual {p0, p2}, Lm0;->c(Ljava/lang/Object;)Ljava/util/Iterator;

    move-result-object p2

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_0

    invoke-interface {p0}, LyF0;->getDescriptor()LAQ1;

    move-result-object v3

    iget-object v4, p0, Lqz;->a:LyF0;

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {p1, v3, v2, v4, v5}, LlC;->k(LAQ1;ILyF0;Ljava/lang/Object;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    invoke-interface {p1, v1}, LlC;->b(LAQ1;)V

    return-void
.end method
