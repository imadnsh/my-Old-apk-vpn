.class public abstract Lot;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LSD0;
.implements Ljava/io/Serializable;


# static fields
.field public static final NO_RECEIVER:Ljava/lang/Object;


# instance fields
.field private final isTopLevel:Z

.field private final name:Ljava/lang/String;

.field private final owner:Ljava/lang/Class;

.field protected final receiver:Ljava/lang/Object;

.field private transient reflected:LSD0;

.field private final signature:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lnt;->a:Lnt;

    sput-object v0, Lot;->NO_RECEIVER:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lot;->receiver:Ljava/lang/Object;

    iput-object p2, p0, Lot;->owner:Ljava/lang/Class;

    iput-object p3, p0, Lot;->name:Ljava/lang/String;

    iput-object p4, p0, Lot;->signature:Ljava/lang/String;

    iput-boolean p5, p0, Lot;->isTopLevel:Z

    return-void
.end method


# virtual methods
.method public varargs call([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lot;->getReflected()LSD0;

    move-result-object v0

    invoke-interface {v0, p1}, LSD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public callBy(Ljava/util/Map;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lot;->getReflected()LSD0;

    move-result-object v0

    invoke-interface {v0, p1}, LSD0;->callBy(Ljava/util/Map;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public compute()LSD0;
    .locals 1

    iget-object v0, p0, Lot;->reflected:LSD0;

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lot;->computeReflected()LSD0;

    move-result-object v0

    iput-object v0, p0, Lot;->reflected:LSD0;

    :cond_0
    return-object v0
.end method

.method public abstract computeReflected()LSD0;
.end method

.method public getAnnotations()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/annotation/Annotation;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0}, Lot;->getReflected()LSD0;

    move-result-object v0

    invoke-interface {v0}, LRD0;->getAnnotations()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public getBoundReceiver()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lot;->name:Ljava/lang/String;

    return-object v0
.end method

.method public getOwner()LnE0;
    .locals 2

    iget-object v0, p0, Lot;->owner:Ljava/lang/Class;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    iget-boolean v1, p0, Lot;->isTopLevel:Z

    if-eqz v1, :cond_1

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->c(Ljava/lang/Class;)LnE0;

    move-result-object v0

    return-object v0

    :cond_1
    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    return-object v0
.end method

.method public getParameters()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LVE0;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0}, Lot;->getReflected()LSD0;

    move-result-object v0

    invoke-interface {v0}, LSD0;->getParameters()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public abstract getReflected()LSD0;
.end method

.method public getReturnType()LzF0;
    .locals 1

    invoke-virtual {p0}, Lot;->getReflected()LSD0;

    move-result-object v0

    invoke-interface {v0}, LSD0;->getReturnType()LzF0;

    move-result-object v0

    return-object v0
.end method

.method public getSignature()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lot;->signature:Ljava/lang/String;

    return-object v0
.end method

.method public getTypeParameters()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LCF0;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0}, Lot;->getReflected()LSD0;

    move-result-object v0

    invoke-interface {v0}, LSD0;->getTypeParameters()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public getVisibility()LJF0;
    .locals 1

    invoke-virtual {p0}, Lot;->getReflected()LSD0;

    move-result-object v0

    invoke-interface {v0}, LSD0;->getVisibility()LJF0;

    move-result-object v0

    return-object v0
.end method

.method public isAbstract()Z
    .locals 1

    invoke-virtual {p0}, Lot;->getReflected()LSD0;

    move-result-object v0

    invoke-interface {v0}, LSD0;->isAbstract()Z

    move-result v0

    return v0
.end method

.method public isFinal()Z
    .locals 1

    invoke-virtual {p0}, Lot;->getReflected()LSD0;

    move-result-object v0

    invoke-interface {v0}, LSD0;->isFinal()Z

    move-result v0

    return v0
.end method

.method public isOpen()Z
    .locals 1

    invoke-virtual {p0}, Lot;->getReflected()LSD0;

    move-result-object v0

    invoke-interface {v0}, LSD0;->isOpen()Z

    move-result v0

    return v0
.end method

.method public isSuspend()Z
    .locals 1

    invoke-virtual {p0}, Lot;->getReflected()LSD0;

    move-result-object v0

    invoke-interface {v0}, LSD0;->isSuspend()Z

    move-result v0

    return v0
.end method
