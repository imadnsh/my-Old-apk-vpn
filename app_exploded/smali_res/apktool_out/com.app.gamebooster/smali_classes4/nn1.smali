.class public final Lnn1;
.super Lno2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnn1$a;
    }
.end annotation


# static fields
.field public static final synthetic g:I


# instance fields
.field public final a:Lv42;

.field public final b:Lv42;

.field public final c:Lg02;

.field public final d:LuD1;

.field public final e:Lg02;

.field public f:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lnn1$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lnn1$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Lno2;-><init>()V

    sget-object v0, Lnn1$c;->i:Lnn1$c;

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lnn1;->a:Lv42;

    sget-object v0, Lnn1$b;->i:Lnn1$b;

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lnn1;->b:Lv42;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object v1

    iput-object v1, p0, Lnn1;->c:Lg02;

    new-instance v2, LuD1;

    invoke-direct {v2, v1}, LuD1;-><init>(Lg02;)V

    iput-object v2, p0, Lnn1;->d:LuD1;

    invoke-static {v0}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object v0

    iput-object v0, p0, Lnn1;->e:Lg02;

    return-void
.end method


# virtual methods
.method public final a()LCo0;
    .locals 1

    iget-object v0, p0, Lnn1;->b:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LCo0;

    return-object v0
.end method

.method public final b(Lcom/onesignal/core/activities/PermissionsActivity;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p4, Lon1;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lon1;

    iget v1, v0, Lon1;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lon1;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, Lon1;

    invoke-direct {v0, p0, p4}, Lon1;-><init>(Lnn1;LyF;)V

    :goto_0
    iget-object p4, v0, Lon1;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lon1;->k:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p3, v0, Lon1;->h:Ljava/lang/String;

    iget-object p2, v0, Lon1;->g:Ljava/lang/String;

    iget-object p1, v0, Lon1;->f:Lnn1;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, Lon1;->f:Lnn1;

    iput-object p2, v0, Lon1;->g:Ljava/lang/String;

    iput-object p3, v0, Lon1;->h:Ljava/lang/String;

    iput v3, v0, Lon1;->k:I

    invoke-static {p1, v0}, Lre1;->h(Landroid/content/Context;LAF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, p0

    :goto_1
    check-cast p4, Ljava/lang/Boolean;

    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p4

    const/4 v0, 0x0

    if-nez p4, :cond_4

    iget-object p1, p1, Lnn1;->c:Lg02;

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1, v0, p2}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_4
    if-eqz p2, :cond_6

    if-nez p3, :cond_5

    goto :goto_2

    :cond_5
    iput-object p2, p1, Lnn1;->f:Ljava/lang/String;

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :cond_6
    :goto_2
    iget-object p1, p1, Lnn1;->c:Lg02;

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1, v0, p2}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1
.end method
