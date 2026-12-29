.class public final synthetic LoB1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LrB1;


# instance fields
.field public final synthetic a:LmB1;

.field public final synthetic b:Lcom/facebook/react/bridge/ReactApplicationContext;


# direct methods
.method public synthetic constructor <init>(LHm;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LoB1;->a:LmB1;

    iput-object p2, p0, LoB1;->b:Lcom/facebook/react/bridge/ReactApplicationContext;

    return-void
.end method


# virtual methods
.method public final getModule(Ljava/lang/String;)Lcom/facebook/react/bridge/NativeModule;
    .locals 2

    iget-object v0, p0, LoB1;->b:Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object v1, p0, LoB1;->a:LmB1;

    check-cast v1, LHm;

    invoke-virtual {v1, p1, v0}, LHm;->getModule(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object p1

    return-object p1
.end method
