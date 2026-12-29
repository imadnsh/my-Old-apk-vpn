.class public final Lje;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LzF0;

.field public final b:Lmg2;

.field public final c:Lv42;


# direct methods
.method public synthetic constructor <init>(LzF0;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lje;-><init>(LzF0;Lmg2;)V

    return-void
.end method

.method public constructor <init>(LzF0;Lmg2;)V
    .locals 1

    const-string v0, "kType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lje;->a:LzF0;

    .line 4
    iput-object p2, p0, Lje;->b:Lmg2;

    .line 5
    new-instance p1, LV7;

    const/16 p2, 0x12

    invoke-direct {p1, p0, p2}, LV7;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lje;->c:Lv42;

    return-void
.end method


# virtual methods
.method public final a()LzF0;
    .locals 1

    iget-object v0, p0, Lje;->a:LzF0;

    return-object v0
.end method
