.class public final LD40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LmB1;


# static fields
.field public static final b:Lv42;


# instance fields
.field public final a:LF11;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ly2;

    const/16 v1, 0x19

    invoke-direct {v0, v1}, Ly2;-><init>(I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    sput-object v0, LD40;->b:Lv42;

    return-void
.end method

.method public constructor <init>()V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LF11;

    invoke-static {}, LpY0;->r()Ljava/util/List;

    move-result-object v1

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v2, Lexpo/modules/adapters/react/ReactAdapterPackage;

    invoke-direct {v2}, Lexpo/modules/adapters/react/ReactAdapterPackage;-><init>()V

    iput-object v2, v0, LF11;->b:Lexpo/modules/adapters/react/ReactAdapterPackage;

    const/4 v2, 0x0

    iput-object v2, v0, LF11;->d:Ljava/util/ArrayList;

    new-instance v2, LHw0;

    const/16 v3, 0x1d

    const/4 v4, 0x0

    invoke-direct {v2, v3, v4}, LHw0;-><init>(IZ)V

    iput-object v1, v2, LHw0;->b:Ljava/lang/Object;

    iput-object v2, v0, LF11;->a:LHw0;

    iput-object v0, p0, LD40;->a:LF11;

    return-void
.end method


# virtual methods
.method public final createNativeModules(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LD40;->a:LF11;

    invoke-virtual {v0, p1}, LF11;->createNativeModules(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final createViewManagers(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LD40;->a:LF11;

    invoke-virtual {v0, p1}, LF11;->createViewManagers(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
