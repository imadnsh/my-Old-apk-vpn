.class public final Lho2;
.super Llo2;
.source "SourceFile"


# instance fields
.field public final i:Z


# direct methods
.method public constructor <init>(LwB1;Ljava/lang/reflect/Method;Z)V
    .locals 1

    const-string v0, "boolean"

    invoke-direct {p0, p1, v0, p2}, Llo2;-><init>(LwB1;Ljava/lang/String;Ljava/lang/reflect/Method;)V

    iput-boolean p3, p0, Lho2;->i:Z

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    if-nez p2, :cond_0

    iget-boolean p1, p0, Lho2;->i:Z

    goto :goto_0

    :cond_0
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    :goto_0
    if-eqz p1, :cond_1

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :cond_1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1
.end method
