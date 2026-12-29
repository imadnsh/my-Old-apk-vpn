.class public abstract LwF0;
.super LsF0;
.source "SourceFile"

# interfaces
.implements LCE0;


# static fields
.field public static final synthetic i:[LqF0;


# instance fields
.field public final g:LHF1;

.field public final h:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFt1;

    const-class v1, LwF0;

    const-string v2, "descriptor"

    const-string v3, "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    aput-object v0, v1, v4

    sput-object v1, LwF0;->i:[LqF0;

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, LWD0;-><init>()V

    new-instance v0, LvF0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LvF0;-><init>(LwF0;I)V

    const/4 v1, 0x0

    invoke-static {v1, v0}, LYI;->w(Lmt;Lte0;)LHF1;

    move-result-object v0

    iput-object v0, p0, LwF0;->g:LHF1;

    sget-object v0, LOM0;->b:LOM0;

    new-instance v1, LvF0;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LvF0;-><init>(LwF0;I)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    iput-object v0, p0, LwF0;->h:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LwF0;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v0

    check-cast p1, LwF0;

    invoke-virtual {p1}, LsF0;->u()LxF0;

    move-result-object p1

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final getName()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "<set-"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v1

    iget-object v1, v1, LxF0;->h:Ljava/lang/String;

    const/16 v2, 0x3e

    invoke-static {v0, v1, v2}, LGD0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v0

    invoke-virtual {v0}, LxF0;->hashCode()I

    move-result v0

    return v0
.end method

.method public final m()LAt;
    .locals 1

    iget-object v0, p0, LwF0;->h:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAt;

    return-object v0
.end method

.method public final p()Lmt;
    .locals 2

    sget-object v0, LwF0;->i:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v0, p0, LwF0;->g:LHF1;

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "getValue(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LIt1;

    return-object v0
.end method

.method public final t()Ltt1;
    .locals 2

    sget-object v0, LwF0;->i:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v0, p0, LwF0;->g:LHF1;

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "getValue(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LIt1;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "setter of "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
