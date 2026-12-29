.class public final LMw;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYE;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LVb;

.field public final c:LNb;

.field public final d:Z

.field public final e:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LVb;LNb;ZZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LMw;->a:Ljava/lang/String;

    iput-object p2, p0, LMw;->b:LVb;

    iput-object p3, p0, LMw;->c:LNb;

    iput-boolean p4, p0, LMw;->d:Z

    iput-boolean p5, p0, LMw;->e:Z

    return-void
.end method


# virtual methods
.method public final a(LIU0;LuU0;Lym;)LEE;
    .locals 0

    new-instance p2, LuZ;

    invoke-direct {p2, p1, p3, p0}, LuZ;-><init>(LIU0;Lym;LMw;)V

    return-object p2
.end method
