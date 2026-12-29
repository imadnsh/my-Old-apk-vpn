.class public final Lex0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOm0;


# instance fields
.field public final a:LCo0;

.field public final b:Lv42;


# direct methods
.method public constructor <init>(LCo0;)V
    .locals 1

    const-string v0, "_prefs"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lex0;->a:LCo0;

    new-instance p1, Lex0$a;

    invoke-direct {p1, p0}, Lex0$a;-><init>(Lex0;)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lex0;->b:Lv42;

    return-void
.end method
