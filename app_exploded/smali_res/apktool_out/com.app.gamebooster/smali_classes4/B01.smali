.class public final LB01;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lbn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LB01$a;
    }
.end annotation


# static fields
.field public static final a:LB01$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LB01$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LB01$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, LB01;->a:LB01$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    sget-object p1, LB01;->a:LB01$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/Exception;

    const-string v0, "Must include gradle module com.onesignal:Location in order to use this functionality!"

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final b(LyF;)Ljava/lang/Object;
    .locals 1

    sget-object p1, LB01;->a:LB01$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/Exception;

    const-string v0, "Must include gradle module com.onesignal:Location in order to use this functionality!"

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final c()Z
    .locals 2

    sget-object v0, LB01;->a:LB01$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/lang/Exception;

    const-string v1, "Must include gradle module com.onesignal:Location in order to use this functionality!"

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0
.end method
