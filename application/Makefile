.PHONY: clean package all deb install start uninstall prepare path source
MVN = mvn
JAR = iptables_GUI-1.0-SNAPSHOT-jar-with-dependencies.jar
MAIN_CLASS = package ru.selezneva.iptables.NetFilterApp
NAME = Netfilter_GUI
PATH = /opt/netfilter-gui/bin
DEB_FILE = netfilter-gui_1.0_amd64.deb
DEB_NAME = netfilter-gui

PATH := /usr/local/sbin:/usr/local/bin:/usr/sbin:/usr/bin:/sbin:/bin:/usr/games:/usr/local/games:/opt/local/bin:/opt/netfilter-gui/bin
export PATH #системная переменная, которая содержит список директорий, где оболочка (shell) ищет исполняемые файлы, когда вы вводите команду.

JAVA_HOME = /usr/lib/jvm/java-21-openjdk-amd64
export JAVA_HOME

clean:
	$(MVN) clean

package:
	$(MVN) package assembly:single

deb:
	jpackage --input target/ \
      --name Netfilter_GUI \
      --main-jar $(JAR) \
      --type deb \
      --java-options '--enable-preview' \
      --linux-deb-maintainer ulya2033@gmail.com
#TODO преустановочные действия
install: deb uninstall
	sudo dpkg -i $(DEB_FILE)

path:
	echo 'export PATH=${PATH}:/opt/netfilter-gui/bin' >> ~/.bashrc

source: path
	 source ~/.bashrc

uninstall:
	sudo dpkg -r $(DEB_NAME)

start:
	$(NAME)

all: clean package deb install path source start

build: clean package deb install path source





