.class public final Lr42;
.super Lhe;
.source "SourceFile"


# instance fields
.field public final g:LuI1;

.field public final h:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Lhe;-><init>(Ljava/lang/String;[Lje;)V

    iput-object p3, p0, Lr42;->g:LuI1;

    iput-object p4, p0, Lr42;->h:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final a(Lhg;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V
    .locals 7

    const-string v0, "moduleName"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lhe;->d()Z

    move-result v3

    iget-boolean v4, p0, Lhe;->e:Z

    invoke-virtual {p0}, Lhe;->c()Ljava/util/ArrayList;

    move-result-object v0

    const/4 v1, 0x0

    new-array v1, v1, [Lexpo/modules/kotlin/jni/ExpectedType;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, [Lexpo/modules/kotlin/jni/ExpectedType;

    new-instance v6, LX5;

    const/16 v0, 0x10

    invoke-direct {v6, p0, p3, p1, v0}, LX5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object v2, p0, Lhe;->a:Ljava/lang/String;

    move-object v1, p2

    invoke-virtual/range {v1 .. v6}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;->registerSyncFunction(Ljava/lang/String;ZZ[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;)V

    return-void
.end method
