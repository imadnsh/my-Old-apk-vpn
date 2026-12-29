.class public final LTF1;
.super LSF1;
.source "SourceFile"


# instance fields
.field public final b:LPc1;


# direct methods
.method public constructor <init>(LPc1;LUF1;)V
    .locals 0

    invoke-direct {p0, p2}, LSF1;-><init>(LUF1;)V

    iput-object p1, p0, LTF1;->b:LPc1;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LTF1;->b:LPc1;

    invoke-interface {v0}, LPc1;->w()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    return-object p1
.end method

.method public final c(Ljava/lang/Object;LpC0;LRF1;)V
    .locals 2

    iget-object v0, p3, LRF1;->b:Ljava/lang/reflect/Field;

    iget-object v1, p3, LRF1;->f:Lpf2;

    invoke-virtual {v1, p2}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_1

    iget-boolean v1, p3, LRF1;->g:Z

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    iget-boolean p3, p3, LRF1;->h:Z

    if-nez p3, :cond_2

    invoke-virtual {v0, p1, p2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :cond_2
    const/4 p1, 0x0

    invoke-static {v0, p1}, LNF1;->d(Ljava/lang/reflect/AccessibleObject;Z)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Lcom/google/gson/JsonIOException;

    const-string p3, "Cannot set value of \'static final\' "

    invoke-static {p3, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
