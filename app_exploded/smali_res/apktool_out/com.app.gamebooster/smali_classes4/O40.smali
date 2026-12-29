.class public final synthetic LO40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/listeners/AdaptyUiTagResolver;
.implements Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;


# instance fields
.field public final synthetic a:Ljava/util/Map;


# direct methods
.method public synthetic constructor <init>(Ljava/util/Map;)V
    .locals 0

    iput-object p1, p0, LO40;->a:Ljava/util/Map;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public replacement(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LO40;->a:Ljava/util/Map;

    invoke-static {p1, v0}, Lcom/adapty/internal/crossplatform/ui/ExtKt;->a(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public timerEndAtDate(Ljava/lang/String;)Ljava/util/Date;
    .locals 1

    iget-object v0, p0, LO40;->a:Ljava/util/Map;

    invoke-static {p1, v0}, Lcom/adapty/internal/crossplatform/ui/ExtKt;->b(Ljava/lang/String;Ljava/util/Map;)Ljava/util/Date;

    move-result-object p1

    return-object p1
.end method
